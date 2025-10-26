-- Create PRODUIT table with all constraints
-- This script creates the product table for the stock management system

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

-- Create index on foreign key for better performance
CREATE INDEX idx_produit_rayon ON PRODUIT(NumRayon);

-- Create sequence for auto-incrementing product IDs
CREATE SEQUENCE seq_produit START WITH 1 INCREMENT BY 1;

-- Sample insert statements (optional)
-- INSERT INTO PRODUIT VALUES (seq_produit.NEXTVAL, 'T-Shirt Sport', 'Bleu', 200, 50, 1, 'M', 0, 29.99);
-- INSERT INTO PRODUIT VALUES (seq_produit.NEXTVAL, 'Pantalon Jean', 'Noir', 500, 30, 1, 'L', 1, 49.99);
