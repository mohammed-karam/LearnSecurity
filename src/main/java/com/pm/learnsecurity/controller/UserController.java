package com.pm.learnsecurity.controller;

import com.pm.learnsecurity.Role;
import com.pm.learnsecurity.model.AuthRequest;
import com.pm.learnsecurity.model.UserEntity;
import com.pm.learnsecurity.repository.UserRepository;
import com.pm.learnsecurity.service.JWTService;
import com.pm.learnsecurity.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JWTService jwtService;

    @PostMapping("/encodePassword")
    public void saveUserWithEncodedPassword(@RequestParam String username, @RequestParam String password, @RequestParam Role role) {
        UserEntity userEntity = new UserEntity();
        userEntity.setUsername(username);
        userEntity.setPassword(passwordEncoder.encode(password));
        userEntity.setIsActive(true);
        userEntity.setRole(role);
        userRepository.save(userEntity);
    }

    @PostMapping("/auth")
    public String authUser(@RequestBody AuthRequest authRequest) {

        Authentication authenticate = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        authRequest.getUsername(),
                        authRequest.getPassword()
                )
        );
        if (authenticate.isAuthenticated()) {
            String role =  authenticate.getAuthorities().iterator().next().getAuthority().replace("ROLE_", "");
            return jwtService.generateToken(authRequest.getUsername(),role);
        }
        return "";
    }
}
