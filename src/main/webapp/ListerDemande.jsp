<%@ page import="models.Demande, java.util.List" language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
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

        .logout {
            color: white;
            text-decoration: none;
            font-size: 18px;
            margin-left: 20px;
        }
    </style>
</head>
<body class="bg-light">
    <nav>
        <span class="navbar-title">Gestion des Employés</span>
        <a href="LoginServlet" class="logout">Se Déconnecter</a>
    </nav>
    <div class="container mt-5">
        <h1 class="text-center mb-4">Liste des Demandes</h1>
        <div class="mb-3">
            <a href="ajouterDemande.jsp" class="btn btn-primary">Ajouter une Demande</a>     
        </div>
        
        <!-- Affichage des messages de feedback -->
        <% 
            String message = (String) session.getAttribute("message");
            String messageType = (String) session.getAttribute("messageType");
            if (message != null && messageType != null) {
        %>
            <div class="alert alert-<%= messageType %>">
                <%= message %>
            </div>
            <% 
                // Supprimer les messages après affichage
                session.removeAttribute("message");
                session.removeAttribute("messageType");
            }
        %>

        <table class="table table-striped table-hover">
            <thead class="table-dark">
                <tr>
                    <th>ID</th>
                    <th>Description</th>
                    <th>Statut</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
			    <% 
			        List<Demande> demandes = (List<Demande>) request.getAttribute("demandes");
			        if (demandes != null) {
			            for (Demande demande : demandes) {
			    %>
			        <tr>
			            <td><%= demande.getId() %></td>
			            <td><%= demande.getDescription() %></td>
			            <td><%= demande.getStatut() == null ? "Non défini" : demande.getStatut() %></td>
			            <td>
			                <a href="DeleteDemandeServlet?id=<%= demande.getId() %>" class="btn btn-sm btn-danger" onclick="return confirm('Êtes-vous sûr de vouloir supprimer cette demande ?');">Supprimer</a>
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
