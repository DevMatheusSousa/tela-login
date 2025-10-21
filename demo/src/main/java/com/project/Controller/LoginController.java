package com.project.Controller;

public class LoginController {
    private String usuarioDoUsuario;
    private String senhaDoUsuario;

    public LoginController(String usuario, String senha) {
        this.usuarioDoUsuario = usuario;
        this.senhaDoUsuario = senha;
    }

    public String getUsuario() {
        return usuarioDoUsuario;
    }

    public String getSenha() {
        return senhaDoUsuario;
    }
}
