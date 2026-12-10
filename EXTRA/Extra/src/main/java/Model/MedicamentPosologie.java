package main.java.Model;
import mg.itu.ObjetDansObjet;

public class MedicamentPosologie {
    private String IdMedicamentPosologie;
    @ObjetDansObjet
    private Medicament medicament;
    private double durreeConsom;
    @ObjetDansObjet
    private Consultation consultation;
    private double Maraina;
    private double Hariva;
    private double Atoandro;

    public MedicamentPosologie(String idMedicamentPosologie, Medicament medicament, double durreeConsom, Consultation consultation, double maraina, double hariva, double atoandro) {
        IdMedicamentPosologie = idMedicamentPosologie;
        this.medicament = medicament;
        this.durreeConsom = durreeConsom;
        this.consultation = consultation;
        Maraina = maraina;
        Hariva = hariva;
        Atoandro = atoandro;
    }

    public MedicamentPosologie() {
    }

    public String getIdMedicamentPosologie() {
        return IdMedicamentPosologie;
    }

    public void setIdMedicamentPosologie(String idMedicamentPosologie) {
        IdMedicamentPosologie = idMedicamentPosologie;
    }

    public Medicament getMedicament() {
        return medicament;
    }

    public void setMedicament(Medicament medicament) {
        this.medicament = medicament;
    }

    public double getDurreeConsom() {
        return durreeConsom;
    }

    public void setDurreeConsom(double durreeConsom) {
        this.durreeConsom = durreeConsom;
    }

    public Consultation getConsultation() {
        return consultation;
    }

    public void setConsultation(Consultation consultation) {
        this.consultation = consultation;
    }

    public double getMaraina() {
        return Maraina;
    }

    public void setMaraina(double maraina) {
        Maraina = maraina;
    }

    public double getHariva() {
        return Hariva;
    }

    public void setHariva(double hariva) {
        Hariva = hariva;
    }

    public double getAtoandro() {
        return Atoandro;
    }

    public void setAtoandro(double atoandro) {
        Atoandro = atoandro;
    }

    
}