package main.java.Model;

public class Medecin {
    private String IdMedecin;
    private String Nom;
    private Etablissement Etablissement;

    public Medecin(String idMedecin, String nom, Etablissement etablissement) {
        IdMedecin = idMedecin;
        Nom = nom;
        Etablissement = etablissement;
    }

    public Medecin() {
    }

    public String getIdMedecin() {
        return IdMedecin;
    }

    public void setIdMedecin(String idMedecin) {
        IdMedecin = idMedecin;
    }

    public String getNom() {
        return Nom;
    }

    public void setNom(String nom) {
        Nom = nom;
    }

    public Etablissement getEtablissement() {
        return Etablissement;
    }

    public void setEtablissement(Etablissement etablissement) {
        Etablissement = etablissement;
    }
}
