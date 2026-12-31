package com.project.url_shortener.repository;

import com.project.url_shortener.model.LinkDetailsModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LinkDetailsRepository extends JpaRepository<LinkDetailsModel, Integer> {

    LinkDetailsModel findByShortCode(String shortCode);

    List<LinkDetailsModel> findAllByUserEmailOrderByCreatedOnDesc(String currentUserEmail);

    LinkDetailsModel findByIdAndUserEmail(Integer id, String currentUserEmail);

    void deleteByIdAndUserEmail(Integer id, String currentUserEmail);
}
