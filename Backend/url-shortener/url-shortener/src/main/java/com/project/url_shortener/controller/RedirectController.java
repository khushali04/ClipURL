package com.project.url_shortener.controller;

import com.project.url_shortener.service.RedirectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
public class RedirectController {

    @Autowired
    private RedirectService redirectService;

    @Value("${app.frontend-url}")
    private String frontendUrl;

    @GetMapping("/{shortCode}")
    public ResponseEntity<Void> redirectURL(@PathVariable String shortCode){
        String ogURL = redirectService.redirectURL(shortCode);

        if(ogURL == null){
            return ResponseEntity
                    .status(HttpStatus.FOUND)
                    .location(URI.create(frontendUrl+"/not-found"))
                    .build();
        }

        return ResponseEntity.
                status(HttpStatus.FOUND)
                .location(URI.create(ogURL))
                .build();
    }
}
