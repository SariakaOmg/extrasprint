package main.java.Service;
import main.java.Model.Medecin;
import main.java.Repository.MedecinRepository;
public class MedecinService {
    private     MedecinRepository medecinRepository;
    public MedecinService() {
        this.medecinRepository = new MedecinRepository();
    }

    public boolean authenticateMedecin(Medecin medecin){
        boolean resultat = medecinRepository.GetMedecinByMotdePasseEtEmailetNom(medecin);
        return resultat;
    }

    public Medecin getMedecinById(String idMedecin) {
        return medecinRepository.getMedecinById(idMedecin);
    }
}
