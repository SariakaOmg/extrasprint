package main.java.Repository;


import main.java.Connexion.DatabaseConnection;
import main.java.Model.Consultation;
import main.java.Model.Patient;
import main.java.Model.Etablissement;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;

public class EtablissementRepository {
    public Etablissement GetEtablissement(String idEtablissement) {
        String sql = "SELECT IdEtablissement, NomEtablissement, AdresseEtablissement FROM Etablissement WHERE IdEtablissement = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, idEtablissement);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Etablissement etablissement = new Etablissement();
                    etablissement.setIdEtablissement(rs.getString("IdEtablissement"));
                    etablissement.setNomEtablissement(rs.getString("NomEtablissement"));
                    etablissement.setAdresseEtablissement(rs.getString("AdresseEtablissement"));
                    return etablissement;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la récupération de l'établissement avec l'id " + idEtablissement, e);
        }
        return null; // Aucun établissement trouvé avec cet id
    }
}