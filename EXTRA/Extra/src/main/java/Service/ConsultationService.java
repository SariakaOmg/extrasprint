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

    public ArrayList<Consultation> getAllConsultations(String idPatient) {
        return consultationRepository.getAllConsultations(idPatient);
    }

    public Consultation getConsultationById(String idConsultation) {
        return consultationRepository.getConsultationById(idConsultation);
    }
}