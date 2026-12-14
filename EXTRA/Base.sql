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


-- 1. Insertion dans Etablissement (ETA1, ETA2, ...)
INSERT INTO Etablissement (IdEtablissement, NomEtablissement, AdresseEtablissement) VALUES
('ETA1', 'Clinique Saint-Luc', 'Rue Ratsimilaho, Antananarivo'),
('ETA2', 'Centre Medical Soarano', 'Avenue de l Independance, Antananarivo'),
('ETA3', 'Hopital Universitaire Analakely', 'Rue Rainitovo, Antananarivo');

-- 2. Insertion dans Patient (PAT1, PAT2, ...)
INSERT INTO Patient (IdPatient, Nom, Prenom, AgePatient, DateNaissance, Email, MotDePasse) VALUES
('PAT1', 'Rakoto', 'Fanja', 24, '2002-05-14', 'fanja.rakoto@example.mg', 'pass_pat1'),
('PAT2', 'Andria', 'Mialy', 31, '1995-09-22', 'mialy.andria@example.mg', 'pass_pat2'),
('PAT3', 'Rabe', 'Hery', 19, '2007-02-10', 'hery.rabe@example.mg', 'pass_pat3'),
('PAT4', 'Rasoa', 'Noro', 42, '1984-11-03', 'noro.rasoa@example.mg', 'pass_pat4');

-- 3. Insertion dans Medecin (MED1, MED2, ...)
INSERT INTO Medecin (IdMedecin, NomMedecin, IdEtablissement, MotDePasse, Email) VALUES
('MED1', 'DrRandria', 'ETA1', 'pass_med1', 'dr.randria@example.mg'),
('MED2', 'Dr. Ravelo', 'ETA2', 'pass_med2', 'dr.ravelo@example.mg'),
('MED3', 'Dr. Razafy', 'ETA3', 'pass_med3', 'dr.razafy@example.mg');

-- 4. Insertion dans Medicament
INSERT INTO Medicament (IdMedicament, libelle) VALUES
('MEDC1', 'Paracetamol 500mg'),
('MEDC2', 'Amoxicilline 1g'),
('MEDC3', 'Ibuprofene 400mg'),
('MEDC4', 'Omeprazole 20mg');