package com.duoc.authentication.service;

import com.duoc.authentication.model.UsuariosModel;
import com.duoc.authentication.repository.UsuariosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationService {

    @Autowired
    private UsuariosRepository usuariosRepository;

    public Boolean validateUser(String username, String password) {
        UsuariosModel usuario = usuariosRepository.getUsuario(username,  password);
        return usuario != null;
    }
}
