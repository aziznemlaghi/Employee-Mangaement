package dao;

import model.Employee;
import util.DatabaseUtil;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

    /**
     * Ajouter un employé
     */
    public void addEmployee(Employee employee) {
        String query = "INSERT INTO Employee (name, department, salary) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, employee.getName());
            pstmt.setString(2, employee.getDepartment());
            pstmt.setBigDecimal(3, employee.getSalary());
            pstmt.executeUpdate();
            
            System.out.println("Employé ajouté avec succès");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Récupérer tous les employés
     */
    public List<Employee> getAllEmployees() {
        List<Employee> employees = new ArrayList<>();
        String query = "SELECT * FROM Employee";
        
        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            
            while (rs.next()) {
                Employee employee = new Employee(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("department"),
                    rs.getBigDecimal("salary")
                );
                employees.add(employee);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return employees;
    }

    /**
     * Récupérer un employé par ID
     */
    public Employee getEmployeeById(int id) {
        String query = "SELECT * FROM Employee WHERE id = ?";
        Employee employee = null;
        
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                employee = new Employee(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("department"),
                    rs.getBigDecimal("salary")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return employee;
    }

    /**
     * Mettre à jour un employé
     */
    public void updateEmployee(Employee employee) {
        String query = "UPDATE Employee SET name = ?, department = ?, salary = ? WHERE id = ?";
        
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, employee.getName());
            pstmt.setString(2, employee.getDepartment());
            pstmt.setBigDecimal(3, employee.getSalary());
            pstmt.setInt(4, employee.getId());
            
            int rowsAffected = pstmt.executeUpdate();
            System.out.println(rowsAffected + " employé(s) mis à jour");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Supprimer un employé
     */
    public void deleteEmployee(int id) {
        String query = "DELETE FROM Employee WHERE id = ?";
        
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, id);
            int rowsAffected = pstmt.executeUpdate();
            System.out.println(rowsAffected + " employé(s) supprimé(s)");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Compter le nombre d'employés
     */
    public int getEmployeeCount() {
        String query = "SELECT COUNT(*) as count FROM Employee";
        int count = 0;
        
        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            
            if (rs.next()) {
                count = rs.getInt("count");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return count;
    }
}
