<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="model.Employee" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Modifier un Employé</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 600px;
            margin: 50px auto;
            padding: 20px;
            background-color: #f4f4f4;
        }
        .container {
            background-color: white;
            padding: 30px;
            border-radius: 8px;
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
        }
        h2 {
            color: #333;
            text-align: center;
        }
        .form-group {
            margin-bottom: 15px;
        }
        label {
            display: block;
            margin-bottom: 5px;
            color: #555;
            font-weight: bold;
        }
        input[type="text"],
        input[type="number"] {
            width: 100%;
            padding: 10px;
            border: 1px solid #ddd;
            border-radius: 4px;
            box-sizing: border-box;
            font-size: 14px;
        }
        input[type="text"]:focus,
        input[type="number"]:focus {
            outline: none;
            border-color: #2196F3;
        }
        .button-group {
            display: flex;
            gap: 10px;
            margin-top: 20px;
        }
        button {
            flex: 1;
            padding: 12px;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            font-size: 16px;
            transition: background-color 0.3s;
        }
        button[type="submit"] {
            background-color: #2196F3;
            color: white;
        }
        button[type="submit"]:hover {
            background-color: #0b7dda;
        }
        .back-button {
            background-color: #f44336;
            color: white;
            text-decoration: none;
            display: inline-block;
            text-align: center;
        }
        .back-button:hover {
            background-color: #da190b;
        }
        .error {
            background-color: #f44336;
            color: white;
            padding: 10px;
            border-radius: 4px;
            margin-bottom: 15px;
        }
        .info {
            background-color: #2196F3;
            color: white;
            padding: 10px;
            border-radius: 4px;
            margin-bottom: 15px;
        }
    </style>
</head>
<body>
    <div class="container">
        <h2>Modifier un Employé</h2>
        
        <% if (request.getAttribute("error") != null) { %>
            <div class="error">
                <%= request.getAttribute("error") %>
            </div>
        <% } %>
        
        <% 
            Employee employee = (Employee) request.getAttribute("employee");
            if (employee != null) {
        %>
            <div class="info">
                Modification de l'employé ID: <%= employee.getId() %>
            </div>
            
            <form action="updateEmployee" method="post">
                <input type="hidden" name="id" value="<%= employee.getId() %>">
                
                <div class="form-group">
                    <label for="name">Nom :</label>
                    <input type="text" id="name" name="name" 
                           value="<%= employee.getName() %>" required>
                </div>
                
                <div class="form-group">
                    <label for="department">Département :</label>
                    <input type="text" id="department" name="department" 
                           value="<%= employee.getDepartment() %>" required>
                </div>
                
                <div class="form-group">
                    <label for="salary">Salaire :</label>
                    <input type="number" id="salary" name="salary" step="0.01" 
                           value="<%= employee.getSalary() %>" required>
                </div>
                
                <div class="button-group">
                    <button type="submit">Mettre à jour</button>
                    <a href="listEmployees" class="back-button" style="line-height: 40px;">Annuler</a>
                </div>
            </form>
        <% 
            } else {
        %>
            <div class="error">
                Employé non trouvé
            </div>
            <a href="listEmployees" class="back-button" style="display: block; margin-top: 20px; padding: 12px; text-align: center;">Retour à la liste</a>
        <% 
            }
        %>
    </div>
</body>
</html>
