package com.project.url_shortener.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Data
@Entity
@Table(name = "links")
public class LinkDetailsModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "original_link")
    private String ogLink;

    @Column(name = "short_code")
    private String shortCode;

//    @Column(name = "user_id")
//    private Integer userId;

    @Column(name = "click_count")
    private Integer clickCount;

    @Column(name = "created_on")
    private Date createdOn;

    @Column(name = "updated_on")
    private Date updatedOn;

    @Column(name = "is_active")
    private Boolean isActive;

    @Column(name = "alias")
    private String alias;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private UserDetailsModel user;
}
