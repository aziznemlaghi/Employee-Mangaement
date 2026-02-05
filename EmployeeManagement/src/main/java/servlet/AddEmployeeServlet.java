package servlet;

import dao.EmployeeDAO;
import model.Employee;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;

@WebServlet("/addEmployee")
public class AddEmployeeServlet extends HttpServlet {
    
    private EmployeeDAO employeeDAO = new EmployeeDAO();

    /**
     * Afficher le formulaire d'ajout
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/addEmployee.jsp").forward(request, response);
    }

    /**
     * Traiter l'ajout d'un employé
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Définir l'encodage pour les caractères spéciaux
        request.setCharacterEncoding("UTF-8");
        
        try {
            // Récupérer les paramètres du formulaire
            String name = request.getParameter("name");
            String department = request.getParameter("department");
            String salaryStr = request.getParameter("salary");
            
            // Validation
            if (name == null || name.trim().isEmpty() ||
                department == null || department.trim().isEmpty() ||
                salaryStr == null || salaryStr.trim().isEmpty()) {
                
                request.setAttribute("error", "Tous les champs sont obligatoires");
                request.getRequestDispatcher("/addEmployee.jsp").forward(request, response);
                return;
            }
            
            BigDecimal salary = new BigDecimal(salaryStr);
            
            // Créer l'objet Employee
            Employee employee = new Employee(name, department, salary);
            
            // Ajouter dans la base de données
            employeeDAO.addEmployee(employee);
            
            // Rediriger vers la liste des employés
            response.sendRedirect("listEmployees");
            
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Le salaire doit être un nombre valide");
            request.getRequestDispatcher("/addEmployee.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Erreur lors de l'ajout de l'employé");
            request.getRequestDispatcher("/addEmployee.jsp").forward(request, response);
        }
    }
}
