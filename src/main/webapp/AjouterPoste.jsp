<%@ page import="models.Demande,models.Utlisateur, java.util.List,  DAO.AjouterUtilisateurDAO" language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%

    List<Utlisateur> u = AjouterUtilisateurDAO.listerUtlisateurs();
    request.setAttribute("nombreUtilisateurs", u.size());
    request.setAttribute("contentPage", "ajouterUtilisateur.jsp");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Ajouter Poste</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
 	<style>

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
<body>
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
	            <option selected>Ajouter</option>
	            <option value="AjouterPosteServlet">Ajouter Poste</option>
	            <option value="AjouterRoleServlet">Ajouter Role</option>
	            <option value="Ajouterdepartementservlet">Ajouter Département</option>
	        </select>


        </div>
        <a href="LoginServlet" class="logout">Se Déconnecter</a>
    </nav>
	<div class="container mt-5">
	        <h1 class="text-center">Ajouter un Poste</h1>
	        
		        <% String message = (String) request.getAttribute("message"); %>
		    <% if (message != null) { %>
		        <div class="alert alert-success mt-3">
		            <%= message %>
		        </div>
		    <% } %>
	        <form action="AjouterPosteServlet" method="post" class="mt-4">
	            <div class="mb-3">
	                <label for="libelle" class="form-label">Libellé du Poste</label>
	                <input type="text" id="libelle" name="libelle" class="form-control" required>
	            </div>
	            <button type="submit" class="btn btn-primary">Ajouter</button>
				<div class="mt-3">
		            <a href="AjouterPosteServlet" class="btn btn-secondary">Retour à la liste des Postes</a>
		        </div>
	        </form>
	    </div>
</body>
</html>