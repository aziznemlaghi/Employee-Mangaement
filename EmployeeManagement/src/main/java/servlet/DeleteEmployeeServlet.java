package servlet;

import dao.EmployeeDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/deleteEmployee")
public class DeleteEmployeeServlet extends HttpServlet {
    
    private EmployeeDAO employeeDAO = new EmployeeDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            String idStr = request.getParameter("id");
            
            if (idStr == null || idStr.trim().isEmpty()) {
                response.sendRedirect("listEmployees");
                return;
            }
            
            int id = Integer.parseInt(idStr);
            
            // Supprimer l'employé
            employeeDAO.deleteEmployee(id);
            
            // Rediriger vers la liste
            response.sendRedirect("listEmployees");
            
        } catch (NumberFormatException e) {
            response.sendRedirect("listEmployees");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("listEmployees");
        }
    }
}
