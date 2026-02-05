<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Employee" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Liste des Employés</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 20px;
            padding: 20px;
            background-color: #f4f4f4;
        }
        .container {
            max-width: 1200px;
            margin: 0 auto;
            background-color: white;
            padding: 30px;
            border-radius: 8px;
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
        }
        h2 {
            color: #333;
            text-align: center;
        }
        .actions {
            margin-bottom: 20px;
            display: flex;
            justify-content: space-between;
            align-items: center;
        }
        .add-button {
            background-color: #4CAF50;
            color: white;
            padding: 10px 20px;
            text-decoration: none;
            border-radius: 4px;
            display: inline-block;
        }
        .add-button:hover {
            background-color: #45a049;
        }
        .home-button {
            background-color: #2196F3;
            color: white;
            padding: 10px 20px;
            text-decoration: none;
            border-radius: 4px;
            display: inline-block;
        }
        .home-button:hover {
            background-color: #0b7dda;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
        }
        th {
            background-color: #4CAF50;
            color: white;
            padding: 12px;
            text-align: left;
            font-weight: bold;
        }
        td {
            padding: 12px;
            border-bottom: 1px solid #ddd;
        }
        tr:hover {
            background-color: #f5f5f5;
        }
        .action-buttons {
            display: flex;
            gap: 10px;
        }
        .edit-button, .delete-button {
            padding: 6px 12px;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            text-decoration: none;
            color: white;
            display: inline-block;
            font-size: 14px;
        }
        .edit-button {
            background-color: #2196F3;
        }
        .edit-button:hover {
            background-color: #0b7dda;
        }
        .delete-button {
            background-color: #f44336;
        }
        .delete-button:hover {
            background-color: #da190b;
        }
        .empty-message {
            text-align: center;
            padding: 40px;
            color: #777;
            font-style: italic;
        }
        .error {
            background-color: #f44336;
            color: white;
            padding: 10px;
            border-radius: 4px;
            margin-bottom: 15px;
        }
        .employee-count {
            color: #666;
            font-size: 14px;
        }
    </style>
    <script>
        function confirmDelete(id, name) {
            if (confirm('Êtes-vous sûr de vouloir supprimer l\'employé "' + name + '" ?')) {
                window.location.href = 'deleteEmployee?id=' + id;
            }
        }
    </script>
</head>
<body>
    <div class="container">
        <h2>Liste des Employés</h2>
        
        <% if (request.getAttribute("error") != null) { %>
            <div class="error">
                <%= request.getAttribute("error") %>
            </div>
        <% } %>
        
        <div class="actions">
            <a href="index.jsp" class="home-button">🏠 Accueil</a>
            <span class="employee-count">
                <% 
                    List<Employee> employees = (List<Employee>) request.getAttribute("employees");
                    if (employees != null) {
                        out.print("Total: " + employees.size() + " employé(s)");
                    }
                %>
            </span>
            <a href="addEmployee" class="add-button">➕ Ajouter un Employé</a>
        </div>
        
        <% 
            if (employees != null && !employees.isEmpty()) {
        %>
            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Nom</th>
                        <th>Département</th>
                        <th>Salaire</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <% 
                        for (Employee employee : employees) {
                    %>
                        <tr>
                            <td><%= employee.getId() %></td>
                            <td><%= employee.getName() %></td>
                            <td><%= employee.getDepartment() %></td>
                            <td><%= String.format("%.2f", employee.getSalary()) %> DT</td>
                            <td>
                                <div class="action-buttons">
                                    <a href="updateEmployee?id=<%= employee.getId() %>" 
                                       class="edit-button">✏️ Modifier</a>
                                    <button onclick="confirmDelete(<%= employee.getId() %>, '<%= employee.getName() %>')" 
                                            class="delete-button">🗑️ Supprimer</button>
                                </div>
                            </td>
                        </tr>
                    <% 
                        }
                    %>
                </tbody>
            </table>
        <% 
            } else {
        %>
            <div class="empty-message">
                <p>Aucun employé trouvé dans la base de données.</p>
                <p>Cliquez sur "Ajouter un Employé" pour commencer.</p>
            </div>
        <% 
            }
        %>
    </div>
</body>
</html>
