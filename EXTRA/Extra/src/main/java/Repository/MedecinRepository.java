package main.java.Repository;

import main.java.Connexion.DatabaseConnection;
import main.java.Model.Consultation;
import main.java.Model.Medecin;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;

public class MedecinRepository {
    
    public Medecin GetMedecin(String idMedecin) {
        String sql = "SELECT IdMedecin, NomMedecin, IdEtablissement FROM Medecin WHERE IdMedecin = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, idMedecin);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Medecin medecin = new Medecin();
                    medecin.setIdMedecin(rs.getString("IdMedecin"));
                    medecin.setNom(rs.getString("NomMedecin"));sz
                    String idEtablissement = rs.getString("IdEtablissement");
                    EtablissementRepository etablissementRepository = new EtablissementRepository();
                    medecin.setEtablissement(etablissementRepository.GetEtablissement(idEtablissement));
                    return medecin;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la récupération du médecin avec l'id " + idMedecin, e);
        }
        return null; // Aucun médecin trouvé avec cet id
    }
    public boolean GetMedecinByMotdePasseEtEmailetNom(Medecin medecin) {
        String sql = "SELECT * FROM Medecin WHERE NomMedecin = ? AND MotDePasse = ? AND Email = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, medecin.getNom());
            stmt.setString(2, medecin.getMotDePasse());
            stmt.setString(3, medecin.getEmail());

            
            try (ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                medecin.setIdMedecin(rs.getString("IdMedecin"));
                return true;
            }
            return false;
        }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la récupération du médecin avec le nom, mot de passe et email fournis", e);
        }
    }
}
