package com.ra.projectJavaService.service;

import com.ra.projectJavaService.model.dto.request.UserDTO;
import com.ra.projectJavaService.model.dto.response.JWTResponse;
import com.ra.projectJavaService.model.entity.StatusRole;
import com.ra.projectJavaService.model.entity.User;

import java.util.List;

public interface UserService {
    List<User> findByRole(StatusRole role);
    User update(Integer id, UserDTO dto);
    void delete (Integer id);
    User findById(Integer id);
    List<User> findAll();
    void logout(String username);
    JWTResponse authenticate(String username, String password);
    User register(UserDTO dto);
    boolean isDuplicate(UserDTO dto);
}
