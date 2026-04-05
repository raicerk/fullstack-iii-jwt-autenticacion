package com.duoc.authentication.service;

import org.springframework.stereotype.Service;

@Service
public class AuthenticationService {

    public Boolean validateUser(String username, String password) {
        return username.equals("admin") && password.equals("admin");
    }
}
