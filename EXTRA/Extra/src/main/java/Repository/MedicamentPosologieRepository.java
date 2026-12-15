package main.java.Repository;
import main.java.Connexion.DatabaseConnection;
import main.java.Model.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;

import javax.print.DocFlavor.STRING;

public class MedicamentPosologieRepository {
    MedicamentRepository medicamentRepository = new MedicamentRepository();
    ConsultationRepository consultationRepository = new ConsultationRepository();

    public String GetDernierIdMedocPoslogie(){
        String requete = "SELECT IdMedicamentPosologie FROM MedicamentPosologie ORDER BY LENGTH(IdMedicamentPosologie) DESC, IdMedicamentPosologie DESC LIMIT 1";
         try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(requete);
         ResultSet rs = stmt.executeQuery()) {

        if (rs.next()) {
            return rs.getString("IdMedicamentPosologie");
        }
        return ""; // table vide
    } catch (SQLException e) {
        throw new RuntimeException("Erreur lors de la récupération du dernier id patient : " + e.getMessage(), e);
    }
    }
    public ArrayList<MedicamentPosologie> GetAllMedicamentPosologie(String idConsultation) {
        ArrayList<MedicamentPosologie> medicamentPosologies = new ArrayList<>();
        String sql = "SELECT IdMedicamentPosologie, IdMedicament, IdConsultation, DureeConsommationEnJour, IdConsultation, maraina, Atoandro, Hariva FROM MedicamentPosologie WHERE IdConsultation = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, idConsultation);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    MedicamentPosologie medicamentPosologie = new MedicamentPosologie();
                    medicamentPosologie.setIdMedicamentPosologie(rs.getString("IdMedicamentPosologie"));
                    medicamentPosologie.setMedicament(medicamentRepository.GetMedicamentById(rs.getString("IdMedicament")));
                    medicamentPosologie.setConsultation(consultationRepository.getConsultationById(rs.getString("IdConsultation")));
                    medicamentPosologie.setDurreeConsom(rs.getDouble("DureeConsommationEnJour"));
                    medicamentPosologie.setMaraina(rs.getDouble("maraina"));
                    medicamentPosologie.setAtoandro(rs.getDouble("Atoandro"));
                    medicamentPosologie.setHariva(rs.getDouble("Hariva"));
                    medicamentPosologies.add(medicamentPosologie);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la récupération des médicaments et posologies pour la consultation avec l'id " + idConsultation, e);
        }
        return medicamentPosologies;
    }

    public void AjouterMedicamentPosologie(MedicamentPosologie medicamentPosologie) {
        String sql = "INSERT INTO MedicamentPosologie (IdMedicamentPosologie ,IdMedicament, IdConsultation, DureeConsommationEnJour, maraina, Atoandro, Hariva) VALUES (?,?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, medicamentPosologie.getIdMedicamentPosologie());
            stmt.setString(1+1, medicamentPosologie.getMedicament().getIdMedicament());
            stmt.setString(2+1, medicamentPosologie.getConsultation().getIdConsultation());
            stmt.setDouble(3+1, medicamentPosologie.getDurreeConsom());
            stmt.setDouble(4+1, medicamentPosologie.getMaraina());
            stmt.setDouble(5+1, medicamentPosologie.getAtoandro());
            stmt.setDouble(6+1, medicamentPosologie.getHariva());

            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de l'ajout du médicament et posologie pour la consultation avec l'id " + medicamentPosologie.getConsultation().getIdConsultation(), e);
        }
    }
}