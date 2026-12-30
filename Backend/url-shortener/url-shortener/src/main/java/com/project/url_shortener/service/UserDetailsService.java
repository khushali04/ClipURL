package com.project.url_shortener.service;

import com.project.url_shortener.dao.UserDao;
import com.project.url_shortener.exception.AuthenticationException;
import com.project.url_shortener.mapper.UserDetailsMapper;
import com.project.url_shortener.model.UserDetailsModel;
import com.project.url_shortener.repository.UserDetailsRepository;
import com.project.url_shortener.util.JwtUtil;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Transactional
@Service
public class UserDetailsService implements org.springframework.security.core.userdetails.UserDetailsService {

    @Autowired
    private UserDetailsRepository userDetailsRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        UserDetailsModel userDetailsModel =  userDetailsRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Invalid credentials"));

        return new User(userDetailsModel.getEmail(),
                userDetailsModel.getPassword(),
                List.of());
    }

    public UserDetailsModel findByEmail(String email) {
        UserDetailsModel userDetailsModel = userDetailsRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Invalid credentials"));
        return userDetailsModel;
    }
}
