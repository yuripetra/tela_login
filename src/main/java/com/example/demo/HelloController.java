package com.example.demo;

import javafx.fxml.FXML;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.io.IOException;


public class HelloController {
    @FXML
    private TextField usuario;
    @FXML
    private PasswordField senha;
    @FXML
    private Hyperlink linkCadastro;

    @FXML
    protected void onIrParaCadastroClick() throws IOException {
        // Chama o metodo da Application para trocar a cena
        HelloApplication.switchScene("cadastro.fxml");
    }

    @FXML
    protected void onLoginButtonClick() throws IOException {
        String nomeDigitado = usuario.getText();
        String senhaDigitada = senha.getText();

        LoginDAO usuarioDao = new LoginDAO();
        boolean logado  = usuarioDao.autenticarUsuario(nomeDigitado, senhaDigitada);

        if (logado == true) {
            IO.println("login realizado com sucesso");
        }else{
            IO.println("usuario ou senha invalido");
        }
            /*String[] partes = logado.get(0).split(" - ");
            String user = partes[0];
            String pass = partes[1];

            String senhaDigitada = senha.getText();
            if(senhaDigitada.equals(pass)){
                IO.println("Login realizado com sucesso!");
            }
            else {
                IO.println("Senha incorreta!");
            }
        } else {
            IO.println("Usuário não cadastrado.");
        }*/
    }
}
