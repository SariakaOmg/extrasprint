package main.java.Controller;
<<<<<<< HEAD
import main.java.Model.Patient;
import mg.itu.Controller;
=======
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import main.java.Model.Patient;
import mg.itu.Controller;
import mg.itu.WebRest;
import utils.ModelView;
>>>>>>> origin/Sprint-1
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
<<<<<<< HEAD
    
=======
    // getall
    @WebRest
    @URLMapping(value="/Getall", methode = "GET")
    public ArrayList<Patient> GetAll(){
        return patientService.GetallPatient();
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
>>>>>>> origin/Sprint-1
}
