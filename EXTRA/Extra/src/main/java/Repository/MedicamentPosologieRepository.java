package main.java.Repository;
import main.java.Connexion.DatabaseConnection;
import main.java.Model.Consultation;
import main.java.Model.Patient;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;

public class MedicamentPosologieRepository {
    MedicamentRepository medicamentRepository = new MedicamentRepository();
    ConsultationRepository consultationRepository = new ConsultationRepository();
    public ArrayList<MedicamentPosologie> GetAllMedicamentPosologie(String idConsultation) {
        ArrayList<MedicamentPosologie> medicamentPosologies = new ArrayList<>();
        String sql = "SELECT IdMedicament, IdConsultation, DureeConsommationEnJour, IdConsultation, maraina, Atoandro, Hariva FROM MedicamentPosologie WHERE IdConsultation = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, idConsultation);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    MedicamentPosologie medicamentPosologie = new MedicamentPosologie();
                    medicamentPosologie.setMedicament(medicamentRepository.GetMedicamentById(rs.getString("IdMedicament")));
                    medicamentPosologie.setConsultation(consultationRepository.GetConsultationById(rs.getString("IdConsultation")));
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
}