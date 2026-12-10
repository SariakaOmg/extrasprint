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
import utils.MaSession;
import mg.itu.Param;

@Controller
public class ConsultationController {
    private ConsultationService consultationService = new ConsultationService();
    @WebRest
    @URLMapping(value = "/consultationDetail", methode = "GET")
    public ModelView consultationDetail(@Param("IdConsultation") String idConsultation) {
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