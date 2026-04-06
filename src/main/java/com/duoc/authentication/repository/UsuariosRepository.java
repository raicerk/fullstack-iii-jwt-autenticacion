package com.duoc.authentication.repository;

import com.duoc.authentication.model.UsuariosModel;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;


@Repository
public class UsuariosRepository {

    private List<UsuariosModel> usuariosList = new ArrayList<>();

    public UsuariosRepository() {
        usuariosList.add(new UsuariosModel("admin", "admin"));
    }

    public UsuariosModel getUsuario(String username, String password) {
        return usuariosList.stream().filter(u -> u.getUsername().equals(username) && u.getPassword().equals(password)).findFirst().orElse(null);
    }

}
