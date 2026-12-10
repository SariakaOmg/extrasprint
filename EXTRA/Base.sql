mysql -u root -p

CREATE DATABASE Extra_Medicale;

Use Extra_Medicale;

CREATE TABLE Patient (
    IdPatient VARCHAR(100) PRIMARY KEY,
    Nom VARCHAR(100),
    Prenom VARCHAR(100),
    AgePatient INT,
    DateNaissance DATE,
    Email VARCHAR(100),
    MotDePasse VARCHAR(100)
);

CREATE TABLE Etablissement (
    IdEtablissement VARCHAR(100) PRIMARY KEY,
    NomEtablissement VARCHAR(100),
    AdresseEtablissement VARCHAR(200)
);



CREATE TABLE Medecin (
    IdMedecin VARCHAR(100) PRIMARY KEY,
    NomMedecin VARCHAR(100),
    IdEtablissement VARCHAR(100),
    MotDePasse VARCHAR(100),
    Email VARCHAR(100),
    CONSTRAINT fk_medecin_etablissement
        FOREIGN KEY (IdEtablissement) REFERENCES Etablissement(IdEtablissement)
);

CREATE TABLE Consultation (
    IdConsultation VARCHAR(100) PRIMARY KEY,
    IdMedecin VARCHAR(100),
    IdPatient VARCHAR(100),
    DateConsultation DATE,
    Temperature DECIMAL(4,1),
    TensionArterielle DECIMAL(4,1),
    Pousse DECIMAL(4,1),
    CONSTRAINT fk_consultation_medecin
        FOREIGN KEY (IdMedecin) REFERENCES Medecin(IdMedecin),
    CONSTRAINT fk_consultation_patient
        FOREIGN KEY (IdPatient) REFERENCES Patient(IdPatient)
);

CREATE TABLE Medicament (
    IdMedicament VARCHAR(100) PRIMARY KEY,
    libelle VARCHAR(100)
);

CREATE TABLE MedicamentPosologie (
    IdMedicamentPosologie VARCHAR(100) PRIMARY KEY,
    IdMedicament VARCHAR(100),
    DureeConsommationEnJour DECIMAL(4,1),
    IdConsultation VARCHAR(100),
    maraina DECIMAL(3,1),
    Atoandro DECIMAL(3,1),
    Hariva DECIMAL(3,1),
    CONSTRAINT fk_posologie_medicament
        FOREIGN KEY (IdMedicament) REFERENCES Medicament(IdMedicament),
    CONSTRAINT fk_posologie_consultation
        FOREIGN KEY (IdConsultation) REFERENCES Consultation(IdConsultation)
);

-- probleme :
-- Mettre dans consultation l'idEtablissement ou le mettre dans le medecin:
-- est ce que medecin iray possible etablissement maro2 ? 
-- ou mettre la posologie quantite a manger pendant une journee car cela peut varier :


