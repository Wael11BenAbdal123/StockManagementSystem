-- Stock Management System Database Schema
-- Author: Wael Ben Abdallah
-- Database: Oracle SQL

-- Table: RAYON (Department/Section)
CREATE TABLE RAYON (
  NumRayon NUMBER PRIMARY KEY,
  Adresse VARCHAR2(100) NOT NULL,
  Surface NUMBER NOT NULL,
  EstActif NUMBER(1) CHECK (EstActif IN (0, 1)),
  CapaciteMax NUMBER NOT NULL,
  NomRayon VARCHAR2(50)
);

-- Table: PRODUIT (Product)
CREATE TABLE PRODUIT (
  NumProd NUMBER PRIMARY KEY,
  DesProd VARCHAR2(100) NOT NULL,
  Couleur VARCHAR2(50),
  Poids NUMBER,
  Qte_Stk NUMBER,
  NumRayon NUMBER,
  Taille VARCHAR2(10) CHECK (Taille IN ('S', 'M', 'L', 'XL')),
  EnPromotion NUMBER(1) CHECK (EnPromotion IN (0, 1)),
  Prix NUMBER,
  CONSTRAINT fk_produit_rayon FOREIGN KEY (NumRayon) REFERENCES RAYON(NumRayon)
);

-- Create sequences for auto-increment (optional)
CREATE SEQUENCE seq_rayon START WITH 1 INCREMENT BY 1;
CREATE SEQUENCE seq_produit START WITH 1 INCREMENT BY 1;
