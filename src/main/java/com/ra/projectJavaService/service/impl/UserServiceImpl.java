package com.ra.projectJavaService.service.impl;

import com.ra.projectJavaService.model.dto.request.UserDTO;
import com.ra.projectJavaService.model.dto.response.JWTResponse;
import com.ra.projectJavaService.model.entity.StatusRole;
import com.ra.projectJavaService.model.entity.User;
import com.ra.projectJavaService.repository.UserRepository;
import com.ra.projectJavaService.security.JWTProvider;
import com.ra.projectJavaService.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JWTProvider jwtProvider;

    @Override
    public boolean isDuplicate(UserDTO dto) {
        return userRepository.findByUsername(dto.getUsername()).isPresent()
                || userRepository.findByEmail(dto.getEmail()).isPresent()
                || userRepository.findByPhoneNumber(dto.getPhoneNumber()).isPresent();
    }

    @Override
    public User register(UserDTO dto) {
        if (isDuplicate(dto)) throw new RuntimeException("Thông tin đã tồn tại");
        User user = User.builder()
                .username(dto.getUsername())
                .fullName(dto.getFullName())
                .passwordHash(passwordEncoder.encode(dto.getPassword()))
                .email(dto.getEmail())
                .phoneNumber(dto.getPhoneNumber())
                .role(dto.getRole())
                .isActive(true)
                .build();
        return userRepository.save(user);
    }

    @Override
    public JWTResponse authenticate(String username, String password) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng"));
        if (!passwordEncoder.matches(password, user.getPasswordHash()))
            throw new RuntimeException("Mật khẩu không đúng");
        String token = jwtProvider.generateToken(username);
        return JWTResponse.builder()
                .username(user.getUsername())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .phoneNumber(user.getPhoneNumber())
                .role(user.getRole())
                .token(token)
                .build();
    }

    @Override
    public void logout(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng"));
        userRepository.save(user);
    }

    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Override
    public User findById(Integer id){
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng với ID: " + id));
    }

    @Override
    public void delete (Integer id) {
        User user = findById(id);
        userRepository.delete(user);
    }

    @Override
    public User update(Integer id, UserDTO dto) {
        User user = findById(id);
        if (isDuplicate(dto)) throw new RuntimeException("Thông tin đã tồn tại");
        user.setUsername(dto.getUsername());
        user.setFullName(dto.getFullName());
        user.setPasswordHash(passwordEncoder.encode(dto.getPassword()));
        user.setEmail(dto.getEmail());
        user.setPhoneNumber(dto.getPhoneNumber());
        user.setRole(dto.getRole());
        user.setIsActive(dto.getIsActive());
        return userRepository.save(user);
    }

    @Override
    public List<User> findByRole(StatusRole role) {
        return userRepository.findByRole(role);
    }
}