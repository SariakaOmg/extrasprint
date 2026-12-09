mysql -u root -p

CREATE DATABASE Extra_Medicale;

Use Extra_Medicale;

CREATE TABLE Patient(
    IdPatient VARCHAR(100),
    Nom VARCHAR(100),
    Prenom VARCHAR(100),
    AgePatient INT,
    DateNaissance DATE,
    Email VARCHAR(100),
    MotDePasse VARCHAR(100)
);

CREATE TABLE Etablissement(
    IdEtablissement VARCHAR(100),
    NomEtablissement VARCHAR(100)
)

CREATE TABLE Medecin(
    IdMedecin VARCHAR(100),
    NomMedecin VARCHAR(100),
    IdEtablissement VARCHAR(100)
);

CREATE TABLE Consultation(
    IdConsultation VARCHAR(100),
    IdMedecin VARCHAR(100),
    IdPatient VARCHAR(100),
    DateConsultation DATE,
    Temperature INT(10.5),
    TensionArterielle INT(10.5),
    Pousse INT(10.5)
);

CREATE TABLE MedicamentPosologie(
    IdMedicamentPosologie VARCHAR(100),
    IdMedicament VARCHAR(100),
    DureeConsommationEnJour INT(5),
    IdConsultation VARCHAR1(100),
    maraina INT(3.5),
    Atoandro INT(3.5),
    Hariva INT(3.5)
);

CREATE TABLE Medicament(
    IdMedicament VARCHAR(100),
    libelle VARCHAR(100)
);

-- probleme :
-- Mettre dans consultation l'idEtablissement ou le mettre dans le medecin:
-- est ce que medecin iray possible etablissement maro2 ? 
-- ou mettre la posologie quantite a manger pendant une journee car cela peut varier :


