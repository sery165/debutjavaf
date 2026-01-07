package com.example.debut; // Vérifiez que c'est bien votre package actuel

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        // 1. Charger votre nouveau fichier FXML (assurez-vous du nom exact)
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("personne.fxml"));

        // 2. Définir une taille de fenêtre plus adaptée à un tableau (ex: 600x400)
        Scene scene = new Scene(fxmlLoader.load(), 600, 450);

        // 3. Personnaliser le titre
        stage.setTitle("TP1 - Gestion de Personnes (Database)");

        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}