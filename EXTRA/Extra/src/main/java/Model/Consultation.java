package main.java.Model;
import java.time.LocalDateTime;
import mg.itu.ObjetDansObjet;

public class Consultation {
    private String IdConsultation;
    @ObjetDansObjet
    private Patient patient;
    @ObjetDansObjet
    private Medecin medecin;
    private LocalDateTime DateConsultation;
    @ObjetDansObjet
    private Parametre p;
    
    public Consultation(String idConsultation, Patient patient, Medecin medecin, LocalDateTime dateConsultation,
            Parametre p) {
        IdConsultation = idConsultation;
        this.patient = patient;
        this.medecin = medecin;
        DateConsultation = dateConsultation;
        this.p = p;
    }
    
    public Consultation() {
    }
    
    public String getIdConsultation() {
        return IdConsultation;
    }
    
    public void setIdConsultation(String idConsultation) {
        IdConsultation = idConsultation;
    }
    
    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }
    
    public Medecin getMedecin() {
        return medecin;
    }

    public void setMedecin(Medecin medecin) {
        this.medecin = medecin;
    }
    
    public LocalDateTime getDateConsultation() {
        return DateConsultation;
    }
    
    public void setDateConsultation(LocalDateTime dateConsultation) {
        DateConsultation = dateConsultation;
    }
    
    public Parametre getP() {
        return p;
    }
    
    public void setP(Parametre p) {
        this.p = p;
    }
}
