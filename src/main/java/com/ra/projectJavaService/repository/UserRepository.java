package com.ra.projectJavaService.repository;

import com.ra.projectJavaService.model.entity.StatusRole;
import com.ra.projectJavaService.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);
    Optional<User> findByPhoneNumber(String phone);

    List<User> findByRole(StatusRole role);
}
