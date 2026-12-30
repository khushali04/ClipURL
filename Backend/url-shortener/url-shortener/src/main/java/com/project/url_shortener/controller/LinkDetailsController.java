package com.project.url_shortener.controller;

import com.project.url_shortener.dao.LinkDao;
import com.project.url_shortener.model.LinkDetailsModel;
import com.project.url_shortener.model.UserDetailsModel;
import com.project.url_shortener.service.LinkDetailsService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/links")
public class LinkDetailsController {

    @Autowired
    private LinkDetailsService linkDetailsService;

    @GetMapping("/user")
    public List<LinkDao> getLinkDetailsByUser() {
        return linkDetailsService.getLinkDetailsByUser();
    }

    @PostMapping("/save")
    public LinkDao saveLinkDetails(@Valid @RequestBody LinkDao linkDao) {
        return linkDetailsService.saveLinkDetails(linkDao);
    }

    @PutMapping("/toggleActive")
    public void toggleActive(@RequestParam("id") Integer id) {
        linkDetailsService.toggleActive(id);
    }

    @DeleteMapping("/remove")
    public void deleteLinkDetails(@RequestParam("id") Integer id) {
        linkDetailsService.deleteLinkDetailsById(id);
    }
}
