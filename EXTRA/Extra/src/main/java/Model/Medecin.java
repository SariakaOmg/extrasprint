package main.java.Model;
import mg.itu.ObjetDansObjet;

public class Medecin {
    private String IdMedecin;
    private String Nom;
    @ObjetDansObjet
    private Etablissement Etablissement;
    private String MotDePasse;
    private String Email;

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

    public String getMotDePasse() {
        return MotDePasse;
    }

    public void setMotDePasse(String motDePasse) {
        MotDePasse = motDePasse;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String email) {
        Email = email;
    }
}
