package main.java.Service;

import java.util.ArrayList;

import main.java.Model.Consultation;
import main.java.Model.Patient;
import main.java.Repository.ConsultationRepository;

public class ConsultationService{
    
    private ConsultationRepository consultationRepository;

    
    public ConsultationService() {
        this.consultationRepository = new ConsultationRepository();
    }

    public String getDernierIdConsultation() {
        return consultationRepository.getDernierIdConsultation();
    }

    public ArrayList<Consultation> getAllConsultations(String idPatient) {
        return consultationRepository.GetAllConsultation(idPatient);
    }

    public Consultation getConsultationById(String idConsultation) {
        return consultationRepository.getConsultationById(idConsultation);
    }

    public void ajouterConsultation(Consultation consultation) {
        consultationRepository.ajouterConsultation(consultation);
    }

    public void GenererIdNouveau(Consultation consultation) {
        String dernierId = consultationRepository.getDernierIdConsultation();
        String nouveauId = "";
        if (dernierId.equals("")) {
            nouveauId = "CONS0";
        } else {
            // on split consultation et on prend le chiffre
            String nombre = dernierId.replaceAll("\\D+", "");
            // on le cast en int
            int ind = Integer.parseInt(nombre);
            ind++;
            nouveauId = "CONS" + ind;
        }
        consultation.setIdConsultation(nouveauId);
    }
}