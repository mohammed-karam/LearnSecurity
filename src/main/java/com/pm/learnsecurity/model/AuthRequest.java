package com.pm.learnsecurity.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.web.bind.annotation.GetMapping;

@Getter
@Setter

public class AuthRequest {
    private String username;
    private String password;
}
