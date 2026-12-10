package main.java.Controller;
import mg.itu.Controller;
import mg.itu.Param;
import mg.itu.URLMapping;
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
        Map<String, Object> model = new HashMap<>();
        ArrayList<Object> ConsultationETmedicamentPosologieList = new ArrayList<>();
        ConsultationETmedicamentPosologieList.add(consultation.getIdConsultation());
        ConsultationETmedicamentPosologieList.add(consultation.getDateConsultation());
        ConsultationETmedicamentPosologieList.add(consultation.getP().getPousse());
        ConsultationETmedicamentPosologieList.add(consultation.getP().getTemperature());
        ConsultationETmedicamentPosologieList.add(consultation.getP().getTension());


        for (MedicamentPosologie mp : medicamentPosologies) {
        ArrayList<Object> mpData = new ArrayList<>();
            mpData.add(mp.getIdMedicamentPosologie());
            mpData.add(mp.getMedicament().getNomMedicament());
            mpData.add(mp.getMedicament().getIdMedicament());
            mpData.add(mp.getDurreeConsom());
            mpData.add(mp.getMaraina());
            mpData.add(mp.getHariva());
            mpData.add(mp.getAtoandro());
            mpData.add(mp.getConsultation().getIdConsultation());
            
            ConsultationETmedicamentPosologieList.add(mpData);
        
        }
        model.put("medicamentPosologieList", ConsultationETmedicamentPosologieList);
        return new ModelView("Ordonance", model);

    }
}