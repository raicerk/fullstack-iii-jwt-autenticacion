package com.duoc.authentication.controller;

import com.duoc.authentication.model.UsuariosModel;
import com.duoc.authentication.model.JwtModel;
import com.duoc.authentication.service.AuthenticationService;
import com.duoc.authentication.service.JwtService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/authentication")
public class AuthenticationController {

    @Autowired
    private JwtService jwtService;
    @Autowired
    private AuthenticationService authenticationService;

    @PostMapping("/login")
    public ResponseEntity<JwtModel> login(@Valid @RequestBody UsuariosModel usuariosModel) {
        String username = usuariosModel.getUsername();
        String password = usuariosModel.getPassword();
        if (authenticationService.validateUser(username, password)) {
            return ResponseEntity.ok(jwtService.generateToken(username));
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }

    @GetMapping("/perfil")
    public String getPerfil() {
        return "¡Felicidades! Estás viendo este mensaje porque tu JWT es válido.";
    }
}