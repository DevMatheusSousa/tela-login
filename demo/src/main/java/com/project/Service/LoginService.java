package com.project.Service;

import java.util.ArrayList;
import java.util.List;

import com.project.Controller.AtualizarController;
import com.project.Controller.BuscarController;
import com.project.Controller.LoginController;
import com.project.Controller.LogoutController;
import com.project.Controller.RemoverController;

public class LoginService extends LoginController {

    List<LoginController> listaDeUsuarios = new ArrayList<LoginController>();

    public LoginService(String usuario, String senha) {
        super(usuario, senha);
    }

    public void adicionarUsuarioNaLista(LoginController loginController) {
        listaDeUsuarios.add(loginController);
    }

    // Metodo que vai ser responsavel por logar o usuario no sistema.
    public boolean login(LoginController tetantivaDeLogin) {
        for (LoginController loginController : listaDeUsuarios) {
            if (loginController.getUsuario().equals(tetantivaDeLogin.getUsuario())
                    && loginController.getSenha().equals(tetantivaDeLogin.getSenha())) {
                System.out.println("Login realizado com sucesso");
                return true;
            }else{
                break;
            }
        }
        System.out.println("Login não realizado");
        return false;

    }

    // Metodo que vai ser responsavel por deslogar o usuario do sistema.
    public boolean deslogar(LogoutController logoutController) {
        if (logoutController.getUsuario() != null && logoutController.getSenha() != null) {
            System.out.println("Deslogado com sucesso");
            return true;
        }
        System.out.println("Deslogado não realizado");
        return false;
    }

    // Metodo que vai ser responsavel por remover o usuario do sistema.
    public boolean remover(RemoverController removerController) {
        if (removerController.getUsuario() != null && removerController.getSenha() != null) {
            listaDeUsuarios.remove(removerController);
            System.out.println("Removido com sucesso");
            return true;
        }
        System.out.println("Removido não realizado");
        return false;
    }

    // metodo que vai ser responsavel por atualizar o usuario do sistema.
    public boolean atualizar(AtualizarController atualizarController) {
        if (atualizarController.getUsuario().contains(atualizarController.getUsuario())) {
            listaDeUsuarios.set(listaDeUsuarios.indexOf(atualizarController.getUsuario()), atualizarController);
            // set e get sao metodos da classe ArrayList que servem para atualizar e buscar
            // um elemento da lista.
            System.out.println("Atualizado com sucesso");
            return true;
        }
        System.out.println("Atualizado não realizado");
        return false;
    }

    // Metodo que vai ser responsavel por buscar o usuario do sistema.
    public boolean buscar(BuscarController buscarController) {
        // logica para buscar o usuario no sistema.
        for (LoginController loginController : listaDeUsuarios) {
            if (loginController.getUsuario().equals(buscarController.getUsuario())) {
                System.out.println("Buscado com sucesso");
                return true;
            }
        }
        System.out.println("Buscado não realizado");
        return false;
    }

    // Metodo responsavel por validar o usuario do sistema usando regex.
    public boolean validarUsuario(LoginController loginController) {
        // regex para validar o usuario.
        if (loginController.getUsuario().matches("^[a-zA-Z0-9]+$")) {
            System.out.println("Usuario validado com sucesso");
            return true;
        }
        System.out.println("Usuario não validado");
        return false;
    }

    // Metodo responsavel por validar a senha do sistema usando regex.
    public boolean validarSenha(LoginController loginController) {
        // regex para validar a senha.
        if (loginController.getSenha().matches("^[a-zA-Z0-9]+$")) {
            System.out.println("Senha validada com sucesso");
            return true;
        }
        System.out.println("Senha não validada");
        return false;
    }

    public static void main(String[] args) {
        LoginService loginService = new LoginService("usuario", "senha123");
        loginService.adicionarUsuarioNaLista(loginService);
        loginService.login(loginService);
        // loginService.validarUsuario(loginService);
    }
}
