package com.example.debut;


import com.example.debut.model.Personne;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.util.ResourceBundle;

public class PersonneController implements Initializable {

    // Liens avec les composants du fichier FXML (fx:id)
    @FXML private TextField txtNom;
    @FXML private TextField txtAge;

    @FXML private TableView<Personne> tablePersonnes;
    @FXML private TableColumn<Personne, String> colNom;
    @FXML private TableColumn<Personne, Integer> colAge;

    // La liste qui contient nos données en temps réel
    private ObservableList<Personne> listePersonnes = FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // 1. On lie les colonnes aux attributs de la classe Personne
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));
        colAge.setCellValueFactory(new PropertyValueFactory<>("age"));

        // 2. On connecte la liste au tableau
        tablePersonnes.setItems(listePersonnes);

        // 3. Écouteur de sélection : quand on clique sur une ligne, on remplit les champs
        tablePersonnes.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                txtNom.setText(newSelection.getNom());
                txtAge.setText(String.valueOf(newSelection.getAge()));
            }
        });
    }

    // --- BOUTON AJOUTER ---
    @FXML
    public void ajouter() {
        try {
            String nom = txtNom.getText();
            int age = Integer.parseInt(txtAge.getText()); // Convertit le texte en nombre

            if (!nom.isEmpty()) {
                Personne p = new Personne(nom, age);
                listePersonnes.add(p);
                viderChamps();
            }
        } catch (NumberFormatException e) {
            System.out.println("Erreur : L'âge doit être un nombre valide.");
        }
    }

    // --- BOUTON MODIFIER ---
    @FXML
    public void modifier() {
        // On récupère l'élément sélectionné
        Personne selectionnee = tablePersonnes.getSelectionModel().getSelectedItem();

        if (selectionnee != null) {
            selectionnee.setNom(txtNom.getText());
            selectionnee.setAge(Integer.parseInt(txtAge.getText()));

            tablePersonnes.refresh(); // Important pour forcer l'affichage à se mettre à jour
            viderChamps();
        }
    }

    // --- BOUTON SUPPRIMER ---
    @FXML
    public void supprimer() {
        Personne selectionnee = tablePersonnes.getSelectionModel().getSelectedItem();

        if (selectionnee != null) {
            listePersonnes.remove(selectionnee);
            viderChamps();
        }
    }

    // Nettoie les champs après une action
    private void viderChamps() {
        txtNom.clear();
        txtAge.clear();
        tablePersonnes.getSelectionModel().clearSelection();
    }
}