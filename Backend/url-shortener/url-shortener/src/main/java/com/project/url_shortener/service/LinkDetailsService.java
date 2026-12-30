package com.project.url_shortener.service;

import com.project.url_shortener.dao.LinkDao;
import com.project.url_shortener.exception.ResourceNotFound;
import com.project.url_shortener.mapper.LinkDetailsMapper;
import com.project.url_shortener.model.LinkDetailsModel;
import com.project.url_shortener.model.UserDetailsModel;
import com.project.url_shortener.repository.LinkDetailsRepository;
import com.project.url_shortener.repository.UserDetailsRepository;
import com.project.url_shortener.util.SecurityUtils;
import jakarta.transaction.Transactional;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Transactional
@Service
public class LinkDetailsService {

    private final String baseUrl = "http://localhost:8080/";

    @Autowired
    private LinkDetailsRepository linkDetailsRepository;

    @Autowired
    private UserDetailsService userDetailsService;

    public List<LinkDao> getLinkDetailsByUser() {

        List<LinkDetailsModel> linkDetailsModels = linkDetailsRepository.findAllByUserEmail(SecurityUtils.getCurrentUserEmail());
        if(linkDetailsModels.isEmpty()){
            return List.of();
        }
        else {
            List<LinkDao> linkDaos = new ArrayList<>();
            for (LinkDetailsModel linkDetailsModel : linkDetailsModels) {
                LinkDao linkDao = LinkDetailsMapper.entityToDao(linkDetailsModel);
                linkDao.setShortUrl(baseUrl + linkDao.getShortCode());
                linkDaos.add(linkDao);
            }
            return linkDaos;
        }
    }

    public LinkDao saveLinkDetails(LinkDao linkDao) {
        linkDao.setId(null);
        LinkDetailsModel linkDetailsModel = LinkDetailsMapper.daoToEntity(linkDao);
        UserDetailsModel userDetailsModel = userDetailsService.findByEmail(SecurityUtils.getCurrentUserEmail());
        linkDetailsModel.setUser(userDetailsModel);
        linkDetailsModel.setCreatedOn(new Date());
        linkDetailsModel.setUpdatedOn(new Date());
        linkDetailsModel.setClickCount(0);
        linkDetailsModel.setIsActive(true);
        //Generate short code
        String randomCode = RandomStringUtils.randomAlphanumeric(8);
        linkDetailsModel.setShortCode(randomCode);
        LinkDetailsModel savedLinkDetailsModel = linkDetailsRepository.save(linkDetailsModel);
        LinkDao savedLinkDao = LinkDetailsMapper.entityToDao(savedLinkDetailsModel);
        savedLinkDao.setShortUrl(baseUrl + savedLinkDao.getShortCode());
        return savedLinkDao;
    }

    public void toggleActive(Integer id) {
        LinkDetailsModel linkDetailsModel = linkDetailsRepository.findByIdAndUserEmail(id, SecurityUtils.getCurrentUserEmail());

        if(linkDetailsModel == null){
            throw new ResourceNotFound("No such link found");
        }

        linkDetailsModel.setIsActive(!linkDetailsModel.getIsActive());
        linkDetailsModel.setUpdatedOn(new Date());
    }

    public void deleteLinkDetailsById(Integer id) {
        LinkDetailsModel linkDetailsModel = linkDetailsRepository.findByIdAndUserEmail(id, SecurityUtils.getCurrentUserEmail());

        if(linkDetailsModel == null){
            throw new ResourceNotFound("No such link found");
        }
        linkDetailsRepository.deleteByIdAndUserEmail(id, SecurityUtils.getCurrentUserEmail());
    }

}
