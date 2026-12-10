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

public class ConsultationRepository {
    EtablissementRepository etablissementRepository;
    PatientRepository patientRepository;
    MedecinRepository medecinRepository;

    // Implementation of the ConsultationRepository class
    public ArrayList<Consultation> GetAllConsultation(String idPatient) {
        ArrayList<Consultation> consultations = new ArrayList<>();
        String sql = "SELECT IdConsultation, IdPatient, IdMedecin, DateConsultation, Tension, Temperature, Pousse FROM Consultation WHERE IdPatient = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, idPatient);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Consultation consultation = new Consultation();
                    consultation.setIdConsultation(rs.getString("IdConsultation"));
                    consultation.Patient(patientRepository.GetPatient(rs.getString("IdPatient")));
                    consultation.Medecin(medecinRepository.GetMedecin(rs.getString("IdMedecin")));
                    Timestamp dateConsultationTs = rs.getTimestamp("DateConsultation");
                    consultation.setDateConsultation(dateConsultationTs != null ? dateConsultationTs.toLocalDateTime() : null);
                    Parametre p = new Parametre();
                    p.setTension(rs.getDouble("Tension"));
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
        String sql = "SELECT IdConsultation, IdPatient, IdMedecin, DateConsultation, Tension, Temperature, Pousse FROM Consultation WHERE IdConsultation = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, idConsultation);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Consultation consultation = new Consultation();
                    consultation.setIdConsultation(rs.getString("IdConsultation"));
                    consultation.Patient(patientRepository.GetPatient(rs.getString("IdPatient")));
                    consultation.Medecin(medecinRepository.GetMedecin(rs.getString("IdMedecin")));
                    Timestamp dateConsultationTs = rs.getTimestamp("DateConsultation");
                    consultation.setDateConsultation(dateConsultationTs != null ? dateConsultationTs.toLocalDateTime() : null);
                    Parametre p = new Parametre();
                    p.setTension(rs.getDouble("Tension"));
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
}