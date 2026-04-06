package com.example.demo;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;


import java.io.IOException;

public class CadastroController {
    @FXML
    private TextField campoUsuario;
    @FXML
    private TextField campoMatricula;
    @FXML
    private PasswordField campoSenha;


    // Metodo chamado ao clicar no botão "Voltar" no cadastro.fxml
    @FXML
    protected void onVoltarClick() throws IOException {
        // Volta para a tela principal
        HelloApplication.switchScene("hello-view.fxml");
    }

    // Metodo chamado ao clicar em "Salvar" (exemplo)
    @FXML
    protected void onSalvarClick() throws IOException {
        // Faça o que precisar aqui antes de trocar a tela
        IO.println("Cadastro salvo!");

        // Após salvar, volta para a tela principal
        HelloApplication.switchScene("hello-view.fxml");
    }
    @FXML
    public void onCadastrarClick() {

        // 1. Lê os valores digitados nos campos da tela
        //    getText() retorna o conteúdo atual do campo como String
        String usuario    = campoUsuario.getText();
        String matricula = campoMatricula.getText();
        String senha   = campoSenha.getText();

        // 2. Validação básica: verifica se algum campo está vazio
        //    isBlank() retorna true se a String for vazia ou só tiver espaços
        if (usuario.isBlank() || senha.isBlank()) {

            // Exibe uma janela de aviso para o usuário
            Alert alerta = new Alert(Alert.AlertType.WARNING);
            alerta.setTitle("Campos obrigatórios");
            alerta.setHeaderText(null);
            alerta.setContentText("Por favor, preencha todos os campos antes de cadastrar.");
            alerta.showAndWait();

            // Interrompe o metodo — não vai ao banco com dados incompletos
            return;
        }

        //Verificar se senha e confirmar senha estão iguais.

        //CRIAR METODOOOOOOOOOOOOOOOO!!!!!!!!!!!!!!!!!!!!!!!!

        // 3. Cria uma instância do LoginDAO
        //    O DAO é quem sabe como falar com o banco de dados.
        //    O Controller apenas coleta os dados da tela e os repassa.
        LoginDAO dao = new LoginDAO();

        // 4. Chama o metodo de cadastro passando os três campos
        //    A partir daqui, a responsabilidade passa para o LoginDAO
        dao.cadastrarUsuario(usuario, senha);

        // 5. Informa ao usuário que o cadastro foi realizado
        Alert sucesso = new Alert(Alert.AlertType.INFORMATION);
        sucesso.setTitle("Cadastro realizado");
        sucesso.setHeaderText(null);
        sucesso.setContentText("Usuário '" + matricula + "' cadastrado com sucesso!");
        sucesso.showAndWait();

        // 6. Limpa os campos após o cadastro (boa prática de UX)
        campoUsuario.clear();
        campoMatricula.clear();
        campoSenha.clear();
    }
}
