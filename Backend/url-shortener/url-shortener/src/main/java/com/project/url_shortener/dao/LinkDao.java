package com.project.url_shortener.dao;

import lombok.Data;

@Data
public class LinkDao {

    private Integer id;
    private String ogLink;
    private String shortCode;
    private String alias;
//    private Integer userId;
    private Integer clickCount;
    private Boolean isActive;
    private String shortUrl;

}
