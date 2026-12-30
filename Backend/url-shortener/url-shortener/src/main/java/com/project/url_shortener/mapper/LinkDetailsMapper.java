package com.project.url_shortener.mapper;

import com.project.url_shortener.dao.LinkDao;
import com.project.url_shortener.model.LinkDetailsModel;

public abstract class LinkDetailsMapper {

    public static LinkDao entityToDao(LinkDetailsModel linkDetailsModel)
    {
        LinkDao linkDao = new LinkDao();
        linkDao.setId(linkDetailsModel.getId());
        linkDao.setOgLink(linkDetailsModel.getOgLink());
        linkDao.setClickCount(linkDetailsModel.getClickCount());
        linkDao.setShortCode(linkDetailsModel.getShortCode());
        linkDao.setAlias(linkDetailsModel.getAlias());
//        linkDao.setUserId(linkDetailsModel.getUser().getId());
        linkDao.setIsActive(linkDetailsModel.getIsActive());
        return linkDao;
    }

    public static LinkDetailsModel daoToEntity(LinkDao linkDao)
    {
        LinkDetailsModel linkDetailsModel = new LinkDetailsModel();
        linkDetailsModel.setId(linkDao.getId());
        linkDetailsModel.setOgLink(linkDao.getOgLink());
        linkDetailsModel.setClickCount(linkDao.getClickCount());
        linkDetailsModel.setShortCode(linkDao.getShortCode());
        linkDetailsModel.setAlias(linkDao.getAlias());
//        linkDetailsModel.setUser(linkDao.ge());
        linkDetailsModel.setIsActive(linkDao.getIsActive());
        return linkDetailsModel;
    }
}
