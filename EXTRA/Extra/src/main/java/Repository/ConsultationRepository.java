package main.java.Repository;
import main.java.Connexion.DatabaseConnection;
import main.java.Model.Consultation;
import main.java.Model.Parametre;
import main.java.Model.Patient;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;

public class ConsultationRepository {
    EtablissementRepository etablissementRepository = new EtablissementRepository();
    PatientRepository patientRepository = new PatientRepository();
    MedecinRepository medecinRepository = new MedecinRepository();

    public void modifierConsultation(Consultation consultation) {
    String sql = "UPDATE Consultation SET DateConsultation = ?, TensionArterielle = ?, Temperature = ?, Pousse = ? WHERE IdConsultation = ?";
    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setTimestamp(1, Timestamp.valueOf(consultation.getDateConsultation()));
        stmt.setDouble(2, consultation.getP().getTension());
        stmt.setDouble(3, consultation.getP().getTemperature());
        stmt.setDouble(4, consultation.getP().getPousse());
        stmt.setString(5, consultation.getIdConsultation());

        stmt.executeUpdate();
    } catch (SQLException e) {
        throw new RuntimeException("Erreur lors de la modification de la consultation " + consultation.getIdConsultation() + " : " + e.getMessage(), e);
    }
    }

    public void supprimerConsultation(String idConsultation) {
        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement s1 = conn.prepareStatement("DELETE FROM MedicamentPosologie WHERE IdConsultation = ?");
                 PreparedStatement s2 = conn.prepareStatement("DELETE FROM Consultation WHERE IdConsultation = ?")) {
                s1.setString(1, idConsultation);
                s1.executeUpdate();
                s2.setString(1, idConsultation);
                s2.executeUpdate();
                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la suppression de la consultation " + idConsultation + " : " + e.getMessage(), e);
        }
    }

    public String getDernierIdConsultation() {
        String sql = "SELECT IdConsultation FROM Consultation ORDER BY LENGTH(IdConsultation) DESC, IdConsultation DESC LIMIT 1";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                return rs.getString("IdConsultation");
            }
            return ""; // table vide
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la récupération du dernier id consultation : " + e.getMessage(), e);
        }
    }

    // Implementation of the ConsultationRepository class
    public ArrayList<Consultation> GetAllConsultation(String idPatient) {
        ArrayList<Consultation> consultations = new ArrayList<>();
        String sql = "SELECT IdConsultation, IdPatient, IdMedecin, DateConsultation, TensionArterielle, Temperature, Pousse FROM Consultation WHERE IdPatient = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, idPatient);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Consultation consultation = new Consultation();
                    consultation.setIdConsultation(rs.getString("IdConsultation"));
                    consultation.setPatient(patientRepository.GetPatient(rs.getString("IdPatient")));
                    consultation.setMedecin(medecinRepository.GetMedecin(rs.getString("IdMedecin")));
                    Timestamp dateConsultationTs = rs.getTimestamp("DateConsultation");
                    consultation.setDateConsultation(dateConsultationTs != null ? dateConsultationTs.toLocalDateTime() : null);
                    Parametre p = new Parametre();
                    p.setTension(rs.getDouble("TensionArterielle"));
                    p.setTemperature(rs.getDouble("Temperature"));
                    p.setPousse(rs.getDouble("Pousse"));
                    consultation.setP(p);
                    consultations.add(consultation);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la récupération des consultations pour le patient avec l'id " + idPatient, e);
        }
        return consultations;
    }

    public Consultation getConsultationById(String idConsultation) {
        String sql = "SELECT IdConsultation, IdPatient, IdMedecin, DateConsultation, TensionArterielle, Temperature, Pousse FROM Consultation WHERE IdConsultation = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, idConsultation);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Consultation consultation = new Consultation();
                    consultation.setIdConsultation(rs.getString("IdConsultation"));
                    consultation.setPatient(patientRepository.GetPatient(rs.getString("IdPatient")));
                    consultation.setMedecin(medecinRepository.GetMedecin(rs.getString("IdMedecin")));
                    Timestamp dateConsultationTs = rs.getTimestamp("DateConsultation");
                    consultation.setDateConsultation(dateConsultationTs != null ? dateConsultationTs.toLocalDateTime() : null);
                    Parametre p = new Parametre();
                    p.setTension(rs.getDouble("TensionArterielle"));
                    p.setTemperature(rs.getDouble("Temperature"));
                    p.setPousse(rs.getDouble("Pousse"));
                    consultation.setP(p);
                    return consultation;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la récupération de la consultation avec l'id " + idConsultation, e);
        }
        return null; // Aucun consultation trouvé avec cet id
    }

    public void ajouterConsultation(Consultation consultation) {
        String sql = "INSERT INTO Consultation (IdConsultation, IdPatient, IdMedecin, DateConsultation, TensionArterielle, Temperature, Pousse) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, consultation.getIdConsultation());
            stmt.setString(2, consultation.getPatient().getIdPatient());
            stmt.setString(3, consultation.getMedecin().getIdMedecin());
            stmt.setTimestamp(4, Timestamp.valueOf(consultation.getDateConsultation()));
            stmt.setDouble(5, consultation.getP().getTension());
            stmt.setDouble(6, consultation.getP().getTemperature());
            stmt.setDouble(7, consultation.getP().getPousse());

            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Erreur lors de l'ajout de la consultation avec l'id " + consultation.getIdConsultation()+ ":" + e.getMessage(), e);
        }
    }

}