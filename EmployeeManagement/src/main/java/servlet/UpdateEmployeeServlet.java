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

@WebServlet("/updateEmployee")
public class UpdateEmployeeServlet extends HttpServlet {
    
    private EmployeeDAO employeeDAO = new EmployeeDAO();

    /**
     * Afficher le formulaire de modification avec les données existantes
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            String idStr = request.getParameter("id");
            
            if (idStr == null || idStr.trim().isEmpty()) {
                response.sendRedirect("listEmployees");
                return;
            }
            
            int id = Integer.parseInt(idStr);
            Employee employee = employeeDAO.getEmployeeById(id);
            
            if (employee == null) {
                request.setAttribute("error", "Employé non trouvé");
                response.sendRedirect("listEmployees");
                return;
            }
            
            // Passer l'employé au JSP
            request.setAttribute("employee", employee);
            request.getRequestDispatcher("/editEmployee.jsp").forward(request, response);
            
        } catch (NumberFormatException e) {
            response.sendRedirect("listEmployees");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("listEmployees");
        }
    }

    /**
     * Traiter la mise à jour
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        request.setCharacterEncoding("UTF-8");
        
        try {
            // Récupérer les paramètres
            String idStr = request.getParameter("id");
            String name = request.getParameter("name");
            String department = request.getParameter("department");
            String salaryStr = request.getParameter("salary");
            
            // Validation
            if (idStr == null || name == null || name.trim().isEmpty() ||
                department == null || department.trim().isEmpty() ||
                salaryStr == null || salaryStr.trim().isEmpty()) {
                
                request.setAttribute("error", "Tous les champs sont obligatoires");
                doGet(request, response);
                return;
            }
            
            int id = Integer.parseInt(idStr);
            BigDecimal salary = new BigDecimal(salaryStr);
            
            // Créer l'objet Employee
            Employee employee = new Employee(id, name, department, salary);
            
            // Mettre à jour dans la base de données
            employeeDAO.updateEmployee(employee);
            
            // Rediriger vers la liste
            response.sendRedirect("listEmployees");
            
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Données invalides");
            doGet(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Erreur lors de la mise à jour");
            doGet(request, response);
        }
    }
}
