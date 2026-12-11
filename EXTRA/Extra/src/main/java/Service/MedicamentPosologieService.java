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

    public void AjouterMedicamentPosologie(main.java.Model.MedicamentPosologie medicamentPosologie) {
        medicamentPosologieRepository.AjouterMedicamentPosologie(medicamentPosologie);
    }
}