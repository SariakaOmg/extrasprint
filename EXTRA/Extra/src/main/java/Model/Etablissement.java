package main.java.Model;

public class Etablissement {
    private String IdEtablissement;
    private String NomEtablissement;
    private String AdresseEtablissement;

    public Etablissement(String idEtablissement, String nomEtablissement, String adresseEtablissement) {
        IdEtablissement = idEtablissement;
        NomEtablissement = nomEtablissement;
        AdresseEtablissement = adresseEtablissement;
    }

    public Etablissement() {
    }

    public String getIdEtablissement() {
        return IdEtablissement;
    }

    public void setIdEtablissement(String idEtablissement) {
        IdEtablissement = idEtablissement;
    }

    public String getNomEtablissement() {
        return NomEtablissement;
    }

    public void setNomEtablissement(String nomEtablissement) {
        NomEtablissement = nomEtablissement;
    }

    public String getAdresseEtablissement() {
        return AdresseEtablissement;
    }

    public void setAdresseEtablissement(String adresseEtablissement) {
        AdresseEtablissement = adresseEtablissement;
    }
}