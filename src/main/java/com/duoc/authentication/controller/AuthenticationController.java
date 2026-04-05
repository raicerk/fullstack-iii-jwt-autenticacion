package com.duoc.authentication.controller;

import com.duoc.authentication.model.AuthenticationModel;
import com.duoc.authentication.model.JwtModel;
import com.duoc.authentication.service.AuthenticationService;
import com.duoc.authentication.service.JwtService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/authentication")
public class AuthenticationController {

    @Autowired
    private JwtService jwtService;
    @Autowired
    private AuthenticationService authenticationService;

    @PostMapping("/login")
    public JwtModel login(@Valid @RequestBody AuthenticationModel autenticationModel) {
        String username = autenticationModel.getUsername();
        String password = autenticationModel.getPassword();
        if (authenticationService.ValidateUser(username, password)) {
            return jwtService.generateToken(username);
        }
        return null;
    }

    @GetMapping("/perfil")
    public String getPerfil() {
        return "¡Felicidades! Estás viendo este mensaje porque tu JWT es válido.";
    }
}