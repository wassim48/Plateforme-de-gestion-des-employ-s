<%@ page import="models.Utlisateur , java.util.List, DAO.AjouterUtilisateurDAO" language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%

    List<Utlisateur> u = AjouterUtilisateurDAO.listerUtlisateurs();
    request.setAttribute("nombreUtilisateurs", u.size());
    request.setAttribute("contentPage", "ajouterUtilisateur.jsp");
%>
    
<!DOCTYPE html>
<html>
<head>
    <title>Liste des Utilisateurs</title>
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
	            <option selected disabled>Ajouter</option>
	            <option value="AjouterPosteServlet">Ajouter Poste</option>
	            <option value="AjouterRoleServlet">Ajouter Role</option>
	            <option value="Ajouterdepartementservlet">Ajouter Département</option>
	        </select>
        </div>
        <a href="LoginServlet" class="logout">Se Déconnecter</a>
    </nav>

    <div class="container">
        <h1>Liste des Utilisateurs</h1>
        <table>
            <thead>
                <tr>
                    <th>Nom</th>
                    <th>Prénom</th>
                    <th>Email</th>
                    <th>Téléphone</th>
                    <th>Salaire</th>
                    <th>Adresse</th>
                    <th>Date de Naissance</th>
                    <th>Date d'Embauche</th>
                    <th>Rôle</th>
                    <th>Poste</th>
                    <th>Département</th>
                    <th style="width: 18em;">Actions</th>
                </tr>
            </thead>
            <tbody>
                <% List<Utlisateur> utlisateurs = (List<Utlisateur>) request.getAttribute("utlisateurs"); %>
                <% if (utlisateurs == null || utlisateurs.isEmpty()) { %>
                    <tr>
                        <td colspan="12" class="no-data">Aucun utilisateur trouvé</td>
                    </tr>
                <% } else { %>
                    <% for (Utlisateur utilisateur : utlisateurs) { %>
                        <tr>
                            <td hidden><%= utilisateur.getId_Util() %></td>
                            <td><%= utilisateur.getNom() %></td>
                            <td><%= utilisateur.getPrenom() %></td>
                            <td><%= utilisateur.getEmail() %></td>
                            <td><%= utilisateur.getTel() %></td>
                            <td><%= utilisateur.getSalaire() %></td>
                            <td><%= utilisateur.getAdresse() %></td>
                            <td><%= utilisateur.getDate_Naissance() %></td>
                            <td><%= utilisateur.getDate_Embauche() %></td>
                            <td><%= utilisateur.getRoleLibelle() %></td>
                            <td><%= utilisateur.getPosteLibelle() %></td>
                            <td><%= utilisateur.getDepartementLibelle() %></td>
                            <td class="actions">
                                <a href="UpdateUtilisateurServlet?id=<%= utilisateur.getId_Util() %>" class="modify">Modifier
                                <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" fill="currentColor" class="bi bi-pen-fill" viewBox="0 0 16 16">
  								<path d="m13.498.795.149-.149a1.207 1.207 0 1 1 1.707 1.708l-.149.148a1.5 1.5 0 0 1-.059 2.059L4.854 14.854a.5.5 0 0 1-.233.131l-4 1a.5.5 0 0 1-.606-.606l1-4a.5.5 0 0 1 .131-.232l9.642-9.642a.5.5 0 0 0-.642.056L6.854 4.854a.5.5 0 1 1-.708-.708L9.44.854A1.5 1.5 0 0 1 11.5.796a1.5 1.5 0 0 1 1.998-.001"/></svg>
                                </a>
                                <a href="DeleteUtilisateurServlet?id=<%= utilisateur.getId_Util() %>" class="delete" onclick="return confirm('Êtes-vous sûr de vouloir supprimer cet utilisateur ?');">Supprimer
                                <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" fill="currentColor" class="bi bi-person-x-fill" viewBox="0 0 16 16">
  								<path fill-rule="evenodd" d="M1 14s-1 0-1-1 1-4 6-4 6 3 6 4-1 1-1 1zm5-6a3 3 0 1 0 0-6 3 3 0 0 0 0 6m6.146-2.854a.5.5 0 0 1 .708 0L14 6.293l1.146-1.147a.5.5 0 0 1 .708.708L14.707 7l1.147 1.146a.5.5 0 0 1-.708.708L14 7.707l-1.146 1.147a.5.5 0 0 1-.708-.708L13.293 7l-1.147-1.146a.5.5 0 0 1 0-.708"/></svg>
                                </a>
                            </td>
                        </tr>
                    <% } %>
                <% } %>
            </tbody>
        </table>
    </div>

</body>
</html>
