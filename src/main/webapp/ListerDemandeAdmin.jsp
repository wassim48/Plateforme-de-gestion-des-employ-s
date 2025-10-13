<%@ page import="models.Demande,models.Utlisateur, java.util.List,  DAO.AjouterUtilisateurDAO" language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%

    List<Utlisateur> u = AjouterUtilisateurDAO.listerUtlisateurs();
    request.setAttribute("nombreUtilisateurs", u.size());
    request.setAttribute("contentPage", "ajouterUtilisateur.jsp");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Liste des Demandes</title>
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
        <h1 class="text-center mb-4">Liste des Demandes</h1>
            <% 
    String message = (String) request.getAttribute("message");
    String messageType = (String) request.getAttribute("messageType"); // "success" ou "danger"
    if (message != null && messageType != null) {
%>
    <div class="alert alert-<%= messageType %> alert-dismissible fade show" role="alert">
        <%= message %>
        <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
    </div>
<% 
    } 
%>
        <table class="table table-striped table-hover">
            <thead class="table-dark mb-3">
                <tr>
                    <th>Description</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
    <% 
        List<Demande> demandes = (List<Demande>) request.getAttribute("demandes");
        if (demandes == null || demandes.isEmpty()) {
    %>
        <tr>
            <td colspan="3" class="text-center">Aucune demande trouvée</td>
        </tr>
    <% 
        } else { 
            for (Demande demande : demandes) {
    %>
        <tr>
    <td hidden><%= demande.getId() %></td>
    <td><%= demande.getDescription() %></td>
    <td hidden>
        <% 
            String statut = demande.getStatut(); 
            if (statut == null) {
                statut = "En attente"; // Statut par défaut
            }
        %>
        <%= statut %>
    </td>
    <td>
        <form action="ValiderRefuserDemandeServlet" method="POST" style="display: inline;">
		    <input type="hidden" name="id" value="<%= demande.getId() %>" />
		    <input type="hidden" name="statut" value="Validée" />
		    <button type="submit" class="btn btn-sm btn-success">Valider</button>
		</form>
		
		<form action="ValiderRefuserDemandeServlet" method="POST" style="display: inline;">
		    <input type="hidden" name="id" value="<%= demande.getId() %>" />
		    <input type="hidden" name="statut" value="Refusée" />
		    <button type="submit" class="btn btn-sm btn-danger">Refuser</button>
		</form>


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
