package main.java.Repository;
import main.java.Connexion.DatabaseConnection;
import main.java.Model.Consultation;
import main.java.Model.Medicament;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;

public class MedicamentRepository {

    public ArrayList<Medicament> GetAllMedicament() {
        ArrayList<Medicament> medicaments = new ArrayList<>();
        String sql = "SELECT IdMedicament, NomMedicament FROM Medicament";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Medicament medicament = new Medicament();
                    medicament.setIdMedicament(rs.getString("IdMedicament"));
                    medicament.setNomMedicament(rs.getString("NomMedicament"));
                    medicaments.add(medicament);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la récupération des médicaments", e);
        }
        return medicaments;
    }

    public Medicament GetMedicamentById(String idMedicament) {
        Medicament medicament = null;
        String sql = "SELECT IdMedicament, NomMedicament FROM Medicament WHERE IdMedicament = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, idMedicament);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    medicament = new Medicament();
                    medicament.setIdMedicament(rs.getString("IdMedicament"));
                    medicament.setNomMedicament(rs.getString("NomMedicament"));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la récupération du médicament avec l'id " + idMedicament, e);
        }
        return medicament;
    }
}