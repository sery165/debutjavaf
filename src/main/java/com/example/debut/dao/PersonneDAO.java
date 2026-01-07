package com.example.debut.dao;

import com.example.debut.model.Personne;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PersonneDAO {

    // Paramètres de connexion
    private final String url = "jdbc:mysql://localhost:3306/gestion_cours";
    private final String user = "root";
    private final String password = ""; // Mets ton mot de passe si tu en as un

    // Méthode pour obtenir la connexion
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }

    // --- 1. AJOUTER UNE PERSONNE ---
    public void ajouter(Personne p) throws SQLException {
        String sql = "INSERT INTO personne (nom, age) VALUES (?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, p.getNom());
            stmt.setInt(2, p.getAge());
            stmt.executeUpdate();
        }
    }

    // --- 2. RÉCUPÉRER TOUTES LES PERSONNES ---
    public List<Personne> getAll() throws SQLException {
        List<Personne> personnes = new ArrayList<>();
        String sql = "SELECT * FROM personne";
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                personnes.add(new Personne(
                        rs.getString("nom"),
                        rs.getInt("age")
                ));
            }
        }
        return personnes;
    }

    // --- 3. MODIFIER UNE PERSONNE ---
    // On utilise l'ancien nom pour identifier quelle ligne modifier
    public void modifier(Personne p, String ancienNom) throws SQLException {
        String sql = "UPDATE personne SET nom = ?, age = ? WHERE nom = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, p.getNom());
            stmt.setInt(2, p.getAge());
            stmt.setString(3, ancienNom);
            stmt.executeUpdate();
        }
    }

    // --- 4. SUPPRIMER UNE PERSONNE ---
    public void supprimer(String nom) throws SQLException {
        String sql = "DELETE FROM personne WHERE nom = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nom);
            stmt.executeUpdate();
        }
    }
}