package main.java.Controller;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import utils.MaSession;

import mg.itu.Controller;
import mg.itu.Param;
import mg.itu.URLMapping;
import mg.itu.WebRest;
import utils.ModelView;
import main.java.Model.*;
import main.java.Service.*;

@Controller
public class MedecinController {
    @WebRest
    @URLMapping(value = "/VersLoginMedecin", methode = "GET")
    public ModelView VersLoginMedecin(@Param("IdPatient") String idPatient) {
        Map<String, ArrayList<Object>> model = new HashMap<>();
        ArrayList<Object> patientData = new ArrayList<>();
        patientData.add(idPatient);
        model.put("IdPatient", patientData);
        return new ModelView("LoginMedecin", model);
    }

    @WebRest
    @URLMapping(value = "/LoginMedecin", methode = "POST")
    public ModelView LoginMedecin(@Param("medecin") Medecin medecin, @Param("IdPatient") String idPatient) {
        MedecinService medecinService = new MedecinService();
        boolean isAuthenticated = medecinService.authenticateMedecin(medecin);
        if (isAuthenticated) {
            // Authentication successful, redirect to the desired page
            Map<String, ArrayList<Object>> model = new HashMap<>();
            ArrayList<Object> patientData = new ArrayList<>();
            patientData.add(idPatient);
            patientData.add(medecin.getIdMedecin());
            model.put("IdPatientEtIdMedecin", patientData);
            return new ModelView("CreateConsultation", model);
        } else {
            // Authentication failed, show an error message
            Map<String, ArrayList<Object>> model = new HashMap<>();
            ArrayList<Object> errorMessage = new ArrayList<>();
            errorMessage.add("Invalid credentials. Please try again.");
            model.put("error", errorMessage);
            return new ModelView("LoginMedecin", model);
        }

    }
}
