package com.example.demo;

import atlantafx.base.theme.PrimerDark;
import atlantafx.base.theme.PrimerLight;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    // Guarda o Stage principal para ser acessado de qualquer controller
    private static Stage primaryStage;

    @Override
    public void start(Stage stage) throws IOException {
        primaryStage = stage;

        // Carrega a tela inicial (hello-view.fxml)
        switchScene("cadastro.fxml");

        primaryStage.setTitle("Qualquer coisa");
        primaryStage.show();
    }

    /**
     * Metodo estático para trocar de tela a partir de qualquer controller.
     *
     * @param fxmlFile Nome do arquivo .fxml (ex: "cadastro.fxml")
     */
    public static void switchScene(String fxmlFile) throws IOException {
        // Carrega o arquivo .fxml do diretório resources/com/example/demo/
        FXMLLoader loader = new FXMLLoader(
                HelloApplication.class.getResource(fxmlFile)
        );

        // Cria a cena com o conteúdo carregado
        Scene scene = new Scene(loader.load());

        // Define a cena no Stage principal
        primaryStage.setScene(scene);
    }

    public static void main(String[] args) {
        launch();
    }
}
