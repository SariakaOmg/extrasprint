package main.java.Service;

import java.util.ArrayList;

import main.java.Model.Consultation;
import main.java.Model.Medecin;
import main.java.Model.Patient;
import main.java.Repository.ConsultationRepository;
import main.java.Service.*;

public class ConsultationService{
    
    private ConsultationRepository consultationRepository;
    private  MedecinService medecinService;

    public void modifierConsultation(Consultation consultation) {
    consultationRepository.modifierConsultation(consultation);
    }

    public void supprimerConsultation(String idConsultation) {
        consultationRepository.supprimerConsultation(idConsultation);
    }

    public ArrayList<Object> MettreDansArrayList(Consultation consultation){
        ArrayList<Object> consultationData = new ArrayList<>();
        consultationData.add(consultation.getIdConsultation());
        consultationData.add(consultation.getDateConsultation());
        consultationData.add(consultation.getPatient().getNom());
        consultationData.add(consultation.getPatient().getPrenom());
        consultationData.add(consultation.getP().getPousse());
        consultationData.add(consultation.getP().getTemperature());
        consultationData.add(consultation.getP().getTension());
        Medecin medecin = medecinService.getMedecinById(consultation.getMedecin().getIdMedecin());
        consultationData.add(medecin.getNom());

        consultationData.add(medecin.getEtablissement().getNomEtablissement());
        consultationData.add(medecin.getEtablissement().getAdresseEtablissement());
        consultationData.add(medecin.getIdMedecin());

        return consultationData;
    }
    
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