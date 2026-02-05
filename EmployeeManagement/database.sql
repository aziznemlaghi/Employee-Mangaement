-- ============================================
-- Script de création de la base de données
-- Gestion des Employés - Java EE
-- ============================================

-- Supprimer la base de données si elle existe
DROP DATABASE IF EXISTS EmployeeDB;

-- Créer la base de données
CREATE DATABASE EmployeeDB CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- Utiliser la base de données
USE EmployeeDB;

-- Créer la table Employee
CREATE TABLE Employee (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    department VARCHAR(100) NOT NULL,
    salary DECIMAL(10, 2) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Insérer des données de test
INSERT INTO Employee (name, department, salary) VALUES
('Ahmed Ben Ali', 'IT', 5500.00),
('Fatma Trabelsi', 'Ressources Humaines', 4800.00),
('Mohamed Jlassi', 'Finance', 6200.00),
('Leila Gharbi', 'Marketing', 5000.00),
('Karim Saidi', 'IT', 5800.00),
('Amira Ben Salem', 'Commercial', 4500.00),
('Youssef Hamdi', 'Production', 4200.00),
('Sonia Mezghani', 'Finance', 5500.00);

-- Afficher les données insérées
SELECT * FROM Employee;

-- Statistiques
SELECT 
    department AS Département,
    COUNT(*) AS Nombre_Employés,
    AVG(salary) AS Salaire_Moyen,
    MIN(salary) AS Salaire_Min,
    MAX(salary) AS Salaire_Max
FROM Employee
GROUP BY department
ORDER BY Salaire_Moyen DESC;
