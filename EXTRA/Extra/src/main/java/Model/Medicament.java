package main.java.Model;
public class Medicament {
    private String IdMedicament;
    private String NomMedicament;

    public Medicament(String idMedicament, String nomMedicament) {
        IdMedicament = idMedicament;
        NomMedicament = nomMedicament;
    }

    public Medicament() {
    }

    public String getIdMedicament() {
        return IdMedicament;
    }

    public void setIdMedicament(String idMedicament) {
        IdMedicament = idMedicament;
    }

    public String getNomMedicament() {
        return NomMedicament;
    }

    public void setNomMedicament(String nomMedicament) {
        NomMedicament = nomMedicament;
    }

}