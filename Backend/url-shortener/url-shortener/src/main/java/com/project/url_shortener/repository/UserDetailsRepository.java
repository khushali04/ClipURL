package com.project.url_shortener.repository;

import com.project.url_shortener.model.UserDetailsModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserDetailsRepository extends JpaRepository<UserDetailsModel, Integer> {
    Optional<UserDetailsModel> findByEmail(String email);

    UserDetailsModel findByResetToken(String token);
}
