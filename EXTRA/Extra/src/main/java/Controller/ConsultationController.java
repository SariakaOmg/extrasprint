package main.java.Controller;
import mg.itu.Controller;
import mg.itu.Param;
import mg.itu.URLMapping;
import mg.itu.WebRest;
import utils.MaSession;
import utils.ModelView;
import java.util.Map;
import java.util.HashMap;

import java.util.ArrayList;

import main.java.Model.*;
import  main.java.Service.*;
import mg.itu.Param;

@Controller
public class ConsultationController {
    private ConsultationService consultationService = new ConsultationService();
    private MedecinService medecinService = new MedecinService();
    private MedicamentService medicamentService = new MedicamentService();

    @URLMapping(value = "/AjouterOrdonnance", methode = "POST")
    public ModelView AjouterOrdonance(@Param("medicamentposologie") MedicamentPosologie medicamentposologie){
        new MedicamentPosologieService().AjouterMedicamentPosologie(medicamentposologie);
        Map<String, ArrayList<Object>> model = new HashMap<>();
        ArrayList<Object> idCons = new ArrayList<>();
        idCons.add(medicamentposologie.getConsultation().getIdConsultation());
        model.put("IdConsultation", idCons);
        ArrayList<Object> consultationData = new ArrayList<>();
        consultationData = consultationService.MettreDansArrayList(consultation);
        consultationData.add("Oui");
        model.put("medicamentPosologieList", consultationData);
        return new ModelView("DetailConsultation", model);
    }

    @URLMapping(value = "/VersModifierOrdonnance", methode = "GET")
    public ModelView VersModifierOrdonnance(@Param("IdConsultation") String idConsultation) {
        Consultation consultation = consultationService.getConsultationById(idConsultation);
        ArrayList<Medicament> AllMedicament = medicamentService.GetAllMedicament();
        Map<String, ArrayList<Object>> model = new HashMap<>();
        ArrayList<Object> idCons = new ArrayList<>();
        idCons.add(idConsultation);
        ArrayList<Object> MedicamnetList = new ArrayList<>();
        for (Medicament medicament : AllMedicament) {
            ArrayList<Object> medicamentData = new ArrayList<>();
            medicamentData.add(medicament.getIdMedicament());
            medicamentData.add(medicament.getNomMedicament());
            MedicamnetList.add(medicamentData);
        }
        model.put("IdConsultation", idCons);
        model.put("MedicamentList", MedicamnetList);
        return new ModelView("AjoutOrdonance", model);
    }
    
    @URLMapping(value = "/CreateConsultation", methode = "POST")
    public ModelView CreateConsultation(@Param("consultation") Consultation consultation, MaSession session) {
        consultationService.GenererIdNouveau(consultation);
        Medecin medecin1 = medecinService.getMedecinById((String) session.getAttribute("IdMedecin"));
        consultation.setMedecin(medecin1);
        consultationService.ajouterConsultation(consultation);
        Map<String, ArrayList<Object>> model = new HashMap<>();
        ArrayList<Object> consultationData = new ArrayList<>();
        consultationData = consultationService.MettreDansArrayList(consultation);
        // consultationData.add(consultation.getIdConsultation());
        // consultationData.add(consultation.getDateConsultation());
        // consultationData.add(consultation.getPatient().getNom());
        // consultationData.add(consultation.getPatient().getPrenom());
        // consultationData.add(consultation.getP().getPousse());
        // consultationData.add(consultation.getP().getTemperature());
        // consultationData.add(consultation.getP().getTension());
        // Medecin medecin = medecinService.getMedecinById(consultation.getMedecin().getIdMedecin());
        // consultationData.add(medecin.getNom());

        // consultationData.add(medecin.getEtablissement().getNomEtablissement());
        // consultationData.add(medecin.getEtablissement().getAdresseEtablissement());
        // consultationData.add(medecin.getIdMedecin());
        consultationData.add("Oui");
        model.put("medicamentPosologieList", consultationData);
        return new ModelView("DetailConsultation", model);
    }
    @URLMapping(value = "/consultationDetail", methode = "GET")
    public ModelView consultationDetail(@Param("IdConsultation") String idConsultation, MaSession session) {
        Consultation consultation = consultationService.getConsultationById(idConsultation);
        ArrayList<MedicamentPosologie> medicamentPosologies = new MedicamentPosologieService().getAllMedicamentPosologie(idConsultation);
        Map<String, ArrayList<Object>> model = new HashMap<>();
        ArrayList<Object> ConsultationETmedicamentPosologieList = new ArrayList<>();
        // 0 IdConsultation
        ConsultationETmedicamentPosologieList.add(consultation.getIdConsultation());
        // 1 DateConsultation
        ConsultationETmedicamentPosologieList.add(consultation.getDateConsultation());
        // 2 NomPatient
        ConsultationETmedicamentPosologieList.add(consultation.getPatient().getNom());
        // 3 PrenomPatient
        ConsultationETmedicamentPosologieList.add(consultation.getPatient().getPrenom());
        // 4 pousse
        ConsultationETmedicamentPosologieList.add(consultation.getP().getPousse());
        // 5 temperature
        ConsultationETmedicamentPosologieList.add(consultation.getP().getTemperature());
        // 6 tension
        ConsultationETmedicamentPosologieList.add(consultation.getP().getTension());
        // 7 Nom Medecin
        ConsultationETmedicamentPosologieList.add(consultation.getMedecin().getNom());
        // 8 Nom Etablissement
        ConsultationETmedicamentPosologieList.add(consultation.getMedecin().getEtablissement().getNomEtablissement());
        // 9 Addresse etablissement
        ConsultationETmedicamentPosologieList.add(consultation.getMedecin().getEtablissement().getAdresseEtablissement());
        // 10 Id Medecin 
        ConsultationETmedicamentPosologieList.add(consultation.getMedecin().getIdMedecin());
        // 11 Cette medecin ou pas
        if (session.getAttribute("IdMedecin") != null && session.getAttribute("IdMedecin").equals(consultation.getMedecin().getIdMedecin())) {
            ConsultationETmedicamentPosologieList.add("Oui");
        } else {
            ConsultationETmedicamentPosologieList.add("Non");
        }

        for (MedicamentPosologie mp : medicamentPosologies) {
        ArrayList<Object> mpData = new ArrayList<>();
        // 0 IdMedicamentPosologie
            mpData.add(mp.getIdMedicamentPosologie());
        // 1 NomMedicament
            mpData.add(mp.getMedicament().getNomMedicament());
        // 2 IdMedicament
            mpData.add(mp.getMedicament().getIdMedicament());
        // 3 durree consommation
            mpData.add(mp.getDurreeConsom());
        // 4 maraina
            mpData.add(mp.getMaraina());
        // 5 hariva
            mpData.add(mp.getHariva());
        // 6 atoandro
            mpData.add(mp.getAtoandro());
        // 7 IdConsultation
            mpData.add(mp.getConsultation().getIdConsultation());
            
            ConsultationETmedicamentPosologieList.add(mpData);
        }
        model.put("medicamentPosologieList", ConsultationETmedicamentPosologieList);
        return new ModelView("DetailConsultation", model);

    }
}