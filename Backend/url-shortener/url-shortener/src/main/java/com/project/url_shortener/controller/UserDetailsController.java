package com.project.url_shortener.controller;

import com.project.url_shortener.dao.ForgotPasswordDao;
import com.project.url_shortener.dao.ResetPasswordDao;
import com.project.url_shortener.dao.UserDao;
import com.project.url_shortener.dao.loginDao;
import com.project.url_shortener.service.AuthService;
import com.project.url_shortener.service.UserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class UserDetailsController {

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody loginDao loginDao) {
//        System.out.println(loginDao);
        String token = authService.login(loginDao.getEmail(),loginDao.getPassword());

        return ResponseEntity.ok(Map.of("token", token));
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody UserDao userDao){
        return authService.register(userDao);
    }

    @PostMapping("/forgot-password")
    public ResponseEntity<?> forgotPassword(@RequestBody ForgotPasswordDao forgotPasswordDao){
        return authService.forgotPassword(forgotPasswordDao);
    }

    @PostMapping("/reset-password")
    public ResponseEntity<?> resetPassword(@RequestBody ResetPasswordDao resetPasswordDao){
        authService.resetPassword(resetPasswordDao);
        return ResponseEntity.ok(Map.of("message", "Password reset successfully"));
    }
}
