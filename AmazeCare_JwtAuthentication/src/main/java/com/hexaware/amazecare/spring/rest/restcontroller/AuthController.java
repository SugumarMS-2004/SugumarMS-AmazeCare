package com.hexaware.amazecare.spring.rest.restcontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import com.hexaware.amazecare.spring.rest.dto.AuthRequest;
import com.hexaware.amazecare.spring.rest.dto.AuthResponse;
import com.hexaware.amazecare.spring.rest.entity.UserInfo;
import com.hexaware.amazecare.spring.rest.repository.UserInfoRepository;
import com.hexaware.amazecare.spring.rest.serviceimpl.JwtService;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserInfoRepository userInfoRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @PostMapping("/register/new")
    public String registerUser(@RequestBody UserInfo userInfo) {
        userInfo.setPassword(passwordEncoder.encode(userInfo.getPassword()));
        userInfoRepository.save(userInfo);
        return "User registration recorded successfully!";
    }

    @PostMapping("/login")
    public AuthResponse loginAndGenerateToken(@RequestBody AuthRequest authRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword())
        );

        if (authentication.isAuthenticated()) {
            UserInfo userInfo = userInfoRepository.findByUsername(authRequest.getUsername())
                    .orElseThrow(() -> new UsernameNotFoundException(
                            "user not found " + authRequest.getUsername()));

            String role = userInfo.getRoles();
            String token = jwtService.generateToken(authRequest.getUsername(), role);

           
            return new AuthResponse(token, userInfo.getUsername(), role);
        } else {
            throw new UsernameNotFoundException("Invalid authentication credentials provided.");
        }
    }
}