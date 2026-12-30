package com.project.url_shortener.service;

import com.project.url_shortener.exception.ResourceNotFound;
import com.project.url_shortener.model.LinkDetailsModel;
import com.project.url_shortener.repository.LinkDetailsRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Transactional
@Service
public class RedirectService {

    @Autowired
    private LinkDetailsRepository linkDetailsRepository;

    public String redirectURL(String shortCode) {
        LinkDetailsModel linkDetailsModel = linkDetailsRepository.findByShortCode(shortCode);
        if(linkDetailsModel == null || !linkDetailsModel.getIsActive()){
//            throw new ResourceNotFound("No such link exists");
            return null;
        }
        linkDetailsModel.setClickCount(linkDetailsModel.getClickCount() + 1);
        return linkDetailsModel.getOgLink();
    }
}
