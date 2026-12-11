package main.java.Service;
import main.java.Repository.MedicamentRepository;
import java.util.ArrayList;

public class MedicamentService {
    private MedicamentRepository medicamentRepository;

    public MedicamentService() {
        this.medicamentRepository = new MedicamentRepository();
    }

    public ArrayList<main.java.Model.Medicament> GetAllMedicament() {
        return medicamentRepository.GetAllMedicament();
    }

    
}
