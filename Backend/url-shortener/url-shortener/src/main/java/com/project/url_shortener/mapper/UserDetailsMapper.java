package com.project.url_shortener.mapper;

import com.project.url_shortener.dao.UserDao;
import com.project.url_shortener.model.UserDetailsModel;

public abstract class UserDetailsMapper {

    public static UserDao entityToDao(UserDetailsModel userDetailsModel)
    {
        UserDao userDao = new UserDao();
        userDao.setId(userDetailsModel.getId());
        userDao.setFirstName(userDetailsModel.getFirstName());
        userDao.setLastName(userDetailsModel.getLastName());
        userDao.setEmail(userDetailsModel.getEmail());
        userDao.setPassword(userDetailsModel.getPassword());
        return  userDao;
    }

    public static UserDetailsModel daoToEntity(UserDao userDao)
    {
        UserDetailsModel userDetailsModel = new UserDetailsModel();
        userDetailsModel.setId(userDao.getId());
        userDetailsModel.setFirstName(userDao.getFirstName());
        userDetailsModel.setLastName(userDao.getLastName());
        userDetailsModel.setEmail(userDao.getEmail());
        userDetailsModel.setPassword(userDao.getPassword());
        return  userDetailsModel;
    }
}
