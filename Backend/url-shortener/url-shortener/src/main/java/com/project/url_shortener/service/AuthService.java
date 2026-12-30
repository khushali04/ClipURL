package com.project.url_shortener.service;

import com.project.url_shortener.dao.ForgotPasswordDao;
import com.project.url_shortener.dao.ResetPasswordDao;
import com.project.url_shortener.dao.UserDao;
import com.project.url_shortener.exception.AuthenticationException;
import com.project.url_shortener.mapper.UserDetailsMapper;
import com.project.url_shortener.model.UserDetailsModel;
import com.project.url_shortener.repository.UserDetailsRepository;
import com.project.url_shortener.util.JwtUtil;
import jakarta.transaction.Transactional;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Transactional
@Service
public class AuthService {

    @Autowired
    private UserDetailsRepository userDetailsRepository;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private EmailService emailService;

    public String login(String email, String password) {

        UserDetailsModel user = (UserDetailsModel) userDetailsRepository.findByEmail(email)
                .orElseThrow(() -> new AuthenticationException("Invalid credentials"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new AuthenticationException("Invalid credentials");
        }

        return jwtUtil.generateToken(user.getEmail());
    }

    public ResponseEntity<?> register(UserDao userDao) {
        Optional<UserDetailsModel> user = userDetailsRepository.findByEmail(userDao.getEmail());
        if (user.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User with this email already exists");
        }
        else{
            userDao.setId(null);
            UserDetailsModel userDetails = UserDetailsMapper.daoToEntity(userDao);
            userDetails.setPassword(passwordEncoder.encode(userDao.getPassword()));
            userDetails.setCreatedOn(new Date());
            userDetails.setUpdatedOn(new Date());
            userDetailsRepository.save(userDetails);
            //send email on account creation
            String subject = "ClipURL - Welcome!!!! Account created";
            String body = """
            Hi %s,
    
            Account has been created successfully. Click here to login
            %s
    
            """.formatted(userDao.getFirstName(), "http://localhost:4200/login");
            emailService.sendNotification(userDao.getEmail(), subject, body);
            return ResponseEntity.ok(Map.of("message", "User created successfully"));
        }
    }

    public ResponseEntity<?> forgotPassword(ForgotPasswordDao forgotPasswordDao) {
        UserDetailsModel userDetailsModel = userDetailsRepository.findByEmail(forgotPasswordDao.getEmail()).orElseThrow(
                () -> new AuthenticationException("Email does not exist")
        );
        if (userDetailsModel == null) {
            return ResponseEntity.notFound().build();
        }

        String token = UUID.randomUUID().toString();

        userDetailsModel.setResetToken(token);
        userDetailsModel.setTokenExpiry(LocalDateTime.now().plusMinutes(30));

        userDetailsRepository.save(userDetailsModel);

//        // For demo: print instead of email
//        System.out.println(
//                "Reset link: http://localhost:4200/reset-password?token=" + token
//        );

        //send email with link
        String subject = "ClipURL - Reset Password";
        String resetLink = "http://localhost:4200/reset-password?token=" + token;
        String body = """
        Hi %s,

        We received a request to reset your password. Use the link below to set up a new password for your account:

        %s

        This link will expire in 30 minutes. If you did not request a password reset, please ignore this email—your password will remain unchanged.
        """.formatted(userDetailsModel.getFirstName(), resetLink);

        emailService.sendEmail(userDetailsModel.getEmail(), subject, body);

        return ResponseEntity.ok(Map.of("message","Email sent successfully"));
    }

    public void resetPassword(ResetPasswordDao resetPasswordDao) {

        UserDetailsModel userDetailsModel = userDetailsRepository.findByResetToken(resetPasswordDao.getToken());

        if(userDetailsModel == null) {
            throw new AuthenticationException("Invalid token");
        }

        if(userDetailsModel.getTokenExpiry().isBefore(LocalDateTime.now())) {
            throw new AuthenticationException("Token is expired");
        }

        userDetailsModel.setPassword(passwordEncoder.encode(resetPasswordDao.getNewPassword()));
        userDetailsModel.setUpdatedOn(new Date());
        userDetailsModel.setTokenExpiry(null);
        userDetailsModel.setResetToken(null);

        userDetailsRepository.save(userDetailsModel);
        //send email on password update
        String subject = "ClipURL - Password change update";
        String body = """
        Hi %s,

        We have successfully updated your password. Click here to login
        %s

        """.formatted(userDetailsModel.getFirstName(), "http://localhost:4200/login");

        emailService.sendNotification(userDetailsModel.getEmail(), subject, body);

    }
}
