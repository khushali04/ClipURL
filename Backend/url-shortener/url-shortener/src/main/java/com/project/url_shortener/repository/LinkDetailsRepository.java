package com.project.url_shortener.repository;

import com.project.url_shortener.model.LinkDetailsModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LinkDetailsRepository extends JpaRepository<LinkDetailsModel, Integer> {
    List<LinkDetailsModel> findAllByUserId(Integer userId);

    LinkDetailsModel findByShortCode(String shortCode);

    Optional<LinkDetailsModel> findByIdAndUserId(Integer id, Integer id1);

    LinkDetailsModel findByUserEmail(String currentUserEmail);

    List<LinkDetailsModel> findAllByUserEmail(String currentUserEmail);

    LinkDetailsModel findByIdAndUserEmail(Integer id, String currentUserEmail);

    void deleteByIdAndUserEmail(Integer id, String currentUserEmail);

    List<LinkDetailsModel> findAllByIsActive(Boolean isActive);
}
