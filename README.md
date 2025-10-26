# Stock Management System

A Java Swing-based stock management application for managing products and departments (rayons).

## Author Information
- **Name:** Wael Ben Abdallah
- **Email:** benabdallah.wael@isaas.u-sfax.tn
- **Phone:** +216 21 780 447
- **Location:** Sfax, Tunisia
- **LinkedIn:** [https://www.linkedin.com/in/wael-benabdallah-096758302](https://www.linkedin.com/in/wael-benabdallah-096758302)

## Project Structure

```
StockManagementSystem/
├── src/
│   ├── Rayon.java          # Department/Section management GUI
│   ├── Produit.java        # Product management GUI
│   ├── Element.java        # Base abstract class
│   └── Test.java           # Main application entry point
├── db/
│   ├── schema.sql          # Complete database schema
│   └── CREATE_PRODUIT.sql  # Product table creation script
├── README.md               # This file
└── .gitignore              # Git ignore rules
```

## Database Schema

### RAYON Table (Department/Section)
- `NumRayon` (NUMBER) - Primary Key
- `Adresse` (VARCHAR2) - Address
- `Surface` (NUMBER) - Surface area in m²
- `EstActif` (NUMBER) - Active status (0 or 1)
- `CapaciteMax` (NUMBER) - Maximum capacity
- `NomRayon` (VARCHAR2) - Department name

### PRODUIT Table (Product)
- `NumProd` (NUMBER) - Primary Key
- `DesProd` (VARCHAR2) - Product description
- `Couleur` (VARCHAR2) - Color
- `Poids` (NUMBER) - Weight in grams
- `Qte_Stk` (NUMBER) - Stock quantity
- `NumRayon` (NUMBER) - Foreign Key to RAYON
- `Taille` (VARCHAR2) - Size (S, M, L, XL)
- `EnPromotion` (NUMBER) - Promotion status (0 or 1)
- `Prix` (NUMBER) - Price

## Database Setup

1. Connect to your Oracle database
2. Run the schema creation script:
   ```sql
   @db/schema.sql
   ```
   Or run individual table scripts:
   ```sql
   @db/CREATE_PRODUIT.sql
   ```

## Running the Application

1. Compile the Java files:
   ```bash
   javac src/*.java
   ```

2. Run the application:
   ```bash
   java -cp src Test
   ```

## Features

- **Product Management:** Add, modify, and delete products
- **Department Management:** Manage storage departments/sections
- **GUI Interface:** User-friendly Swing-based interface
- **Database Integration:** Ready for Oracle database connection

## Technologies Used

- Java SE
- Swing (GUI)
- Oracle Database (SQL)

## Future Enhancements

- Database connectivity implementation (JDBC)
- CRUD operations with database persistence
- Search and filter functionality
- Reports generation
- User authentication

## License

Educational project for ISAAS University
