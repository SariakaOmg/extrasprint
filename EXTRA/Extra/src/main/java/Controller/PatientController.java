package main.java.Controller;
import main.java.Model.Consultation;
import main.java.Model.Patient;
import mg.itu.Controller;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import main.java.Model.Patient;
import mg.itu.Controller;
import mg.itu.WebRest;
import utils.ModelView;
import mg.itu.URLMapping;
import main.java.Service.*;
import mg.itu.Param;

@Controller
public class PatientController {
    // PatientService patientService;
    PatientService patientService = new PatientService();
    // CRUD 
    // Supprimer 
    @URLMapping(value="/delete", methode = "GET")
    public void Supprimer(@Param("IdPat") String id){
        patientService.supprimerPatient(id);
    }
    // Ajouter
    @URLMapping(value="/Ajouter", methode = "GET")
    public void Ajouter(@Param("patient") Patient patient){
        patientService.ajouterPatient(patient);
    }
    // Modifier
    @URLMapping(value="/Modifier", methode = "GET")
    public void Modifier(@Param("Patient") Patient p){
        patientService.modifierPatient(p.getIdPatient(),p);
    }
    
    // getall
    @WebRest
    @URLMapping(value="/Getall", methode = "GET")
    public ArrayList<Patient> GetAll(){
        return patientService.GetallPatient();
    }

    @WebRest
    @URLMapping(value="/consultation", methode = "GET")
    public ModelView GetAllConsultationPatient(@Param("IdPatient") String idPatient){
        ArrayList<Consultation> consultations = patientService.getAllConsultations(idPatient);
        Map<String, ArrayList<Object>> donnee = new HashMap<>();
        ArrayList<Object> donnees = new ArrayList<>();
        for (Consultation consultation : consultations) {
        ArrayList<Object> donnees2 = new ArrayList<>();
            //0
            donnees2.add(consultation.getIdConsultation());
            //1
            donnees2.add(consultation.getPatient().getIdPatient());
            //2
            donnees2.add(consultation.getPatient().getNom());
            //3
            donnees2.add(consultation.getPatient().getPrenom());
            //4
            donnees2.add(consultation.getPatient().getAge());
            //5
            donnees2.add(consultation.getPatient().getDateNaissance());
            //6
            donnees2.add(consultation.getPatient().getEmail());
            //7
            donnees2.add(consultation.getPatient().getMotdePasse());
            //8
            donnees2.add(consultation.getMedecin().getIdMedecin());
            //9
            donnees2.add(consultation.getMedecin().getNom());
            //10
            donnees2.add(consultation.getMedecin().getEtablissement().getIdEtablissement());
            //11
            donnees2.add(consultation.getMedecin().getEtablissement().getNomEtablissement());
            //12
            donnees2.add(consultation.getMedecin().getEtablissement().getAdresseEtablissement());
            //13
            donnees2.add(consultation.getDateConsultation());
            //14
            donnees2.add(consultation.getP().getIdParametre());
            //15
            donnees2.add(consultation.getP().getTension());
            //16
            donnees2.add(consultation.getP().getTemperature());
            //17
            donnees2.add(consultation.getP().getPousse());

            donnees.add(donnees2);
        }

        donnee.put("donneconsultation",donnees);
        if(consultations.size() > 0){
            return new ModelView("ConsultationPatient",donnee);
        }else{
            return new ModelView("ConsultationPatient",null);
        }

    }

    @URLMapping(value="/patient", methode = "GET")
    public ModelView getPatientDetail(@Param("idPatient") String idPatient){
        Patient p = patientService.getPatient(idPatient);
        Map<String, ArrayList<Object>> donnee = new HashMap<>();
        ArrayList<Object> donnnees1 = new ArrayList<>();
        donnnees1.add(p.getAge());
        donnnees1.add(p.getEmail());
        donnnees1.add(p.getIdPatient());
        donnnees1.add(p.getMotdePasse());
        donnnees1.add(p.getNom());
        donnnees1.add(p.getPrenom());
        donnnees1.add(p.getDateNaissance());


        donnee.put("donnepatient",donnnees1);
        if(p != null){
            return new ModelView("PatientDetail",donnee);
        }else{
            return new ModelView("PatientDetail",null);
        }
    }
}
