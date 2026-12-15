package main.java.Service;

import java.util.ArrayList;

import main.java.Model.MedicamentPosologie;
import main.java.Model.Patient;
import main.java.Repository.MedicamentPosologieRepository;

public class MedicamentPosologieService {

    private MedicamentPosologieRepository medicamentPosologieRepository;
    public MedicamentPosologieService() {
        this.medicamentPosologieRepository = new MedicamentPosologieRepository();
    }
    public ArrayList<MedicamentPosologie> getAllMedicamentPosologie(String idConsultation) {
        return medicamentPosologieRepository.GetAllMedicamentPosologie(idConsultation);
    }

    public void GenererIdNouveau(main.java.Model.MedicamentPosologie medicamentPosologie){
        String dernier = medicamentPosologieRepository.GetDernierIdMedocPoslogie();
        String nouveauId = "";
        if(dernier.equals("")){
            nouveauId = "MEP0";
        }else{
            String nombre = dernier.replaceAll("\\D+", "");
            int ind = Integer.parseInt(nombre);
            ind++;
            nouveauId = "MEP"+ind;
        }
        medicamentPosologie.setIdMedicamentPosologie(nouveauId);
    }

    public void AjouterMedicamentPosologie(main.java.Model.MedicamentPosologie medicamentPosologie) {
        GenererIdNouveau(medicamentPosologie);
        medicamentPosologieRepository.AjouterMedicamentPosologie(medicamentPosologie);
    }
}