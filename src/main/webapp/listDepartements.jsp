<%@ page import="models.Departement,models.Utlisateur, java.util.List, DAO.AjouterUtilisateurDAO" language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%

    List<Utlisateur> u = AjouterUtilisateurDAO.listerUtlisateurs();
    request.setAttribute("nombreUtilisateurs", u.size());
    request.setAttribute("contentPage", "ajouterUtilisateur.jsp");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Liste des Départements</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
      <style>

        body {
            font-family: Arial, sans-serif;
            background-color: #f8f9fa;
            margin: 0;
            padding: 0;
        }

        .container {
            width: 98%;
            margin: 20px auto;
        }

        h1 {
            text-align: center;
            margin-bottom: 30px;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            background-color: white;
            margin-bottom: 30px;
        }

        table, th, td {
            border: 1px solid #ddd;
        }

        th, td {
            padding: 12px 15px;
            text-align: left;
        }

        th {
            background-color: #1C2942;
            color: white;
            text-align: center;
        }

        tr:nth-child(even) {
            background-color: #f2f2f2;
        }

        tr:hover {
            background-color: #ddd;
        }

        .actions a {
            margin-right: 10px;
            text-decoration: none;
            padding: 5px 10px;
            border-radius: 5px;
        }

        .actions a.modify {
            background-color: #ffc107;
            color: #fff;
        }

        .actions a.delete {
            background-color: #dc3545;
            color: #fff;
        }

       nav {
            background-color: #0B162C;
            padding: 10px;
            display: flex;
            justify-content: space-between; 
            align-items: center;
        }

        .navbar-title {
            color: white;
            font-size: 24px;
        }

        .navbar-content {
            display: flex;
            justify-content: center;
            flex-grow: 1; 
            gap: 20px; 
        }

        .navbar-content a {
            color: white;
            padding: 10px 20px;
            text-decoration: none;
            font-size: 18px;
        }

        .navbar-content a:hover {
            background-color: #555;
        }

        .logout {
            color: white;
            text-decoration: none;
            font-size: 18px;
            margin-left: 20px;
        }
        .navbar-user-count{
        	color: red;
        	font-size: 15px;
        }


    </style>
</head>
<body class="bg-light">
<nav>
        <span class="navbar-title">Gestion des Employés</span>
        <div class="navbar-content">
            <a href="ListerUtlisateurs">Liste des Utilisateurs</a>
            <a href="listerDemandeAdminServlet">Liste des Demmandes</a>
            <a href="AjouterUtilisateurServlet">Utilisateur Non Validé
		        <span class="navbar-user-count">
		            <sup><%= request.getAttribute("nombreUtilisateurs") != null ? request.getAttribute("nombreUtilisateurs") : 0 %> utilisateurs</sup>
		        </span>
	        </a>
	        <select class="form-select" style="width: 12rem; background-color: #526779; color: white;" onchange="window.location.href=this.value;">
	            <option selected disabled>Ajouter</option>
	            <option value="AjouterPosteServlet">Ajouter Poste</option>
	            <option value="AjouterRoleServlet">Ajouter Role</option>
	            <option value="Ajouterdepartementservlet">Ajouter Département</option>
	        </select>
        </div>
        <a href="LoginServlet" class="logout">Se Déconnecter</a>
    </nav>
    <div class="container mt-5">
        <h1 class="text-center mb-4">Liste des Départements</h1>
        <div class="mb-3">
            <a href="ajouterdepatement.jsp" class="btn btn-primary">Ajouter un Département</a>
        </div>

        <table class="table table-striped table-hover">
            <thead class="table-dark mb-3">
                <tr>
                    <th>ID</th>
                    <th>Libellé</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <% 
                    List<Departement> departements = (List<Departement>) request.getAttribute("departements");
                    if (departements == null || departements.isEmpty()) {
                %>
                    <tr>
                        <td colspan="3" class="text-center">Aucun département trouvé</td>
                    </tr>
                <% 
                    } else { 
                        for (Departement departement : departements) {
                %>
                    <tr>
                        <td><%= departement.getId_Dep() %></td>
                        <td><%= departement.getLibelle() %></td>
                        <td>
                            <!-- Action pour supprimer le département -->
                            <a href="DeleteDepartementServlet?id=<%= departement.getId_Dep() %>" name="id" class="btn btn-sm btn-danger" onclick="return confirm('Êtes-vous sûr de vouloir supprimer ce département ?');">Supprimer</a>
                        </td>
                    </tr>
                <% 
                        } 
                    }
                %>
            </tbody>
        </table>
    </div>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>