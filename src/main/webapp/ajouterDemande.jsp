<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Ajouter une Demande</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        nav {
            background-color: #0B162C;
            padding: 10px;
            display: flex;
            justify-content: space-between; 
            align-items: center;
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
<body>
	<nav>
        <span class="navbar-title">Gestion des Employés</span>
        <div class="navbar-content">
            <a href="listerDemandeServlet">Liste des Demmandes</a>
        </div>
        <a href="LoginServlet" class="logout">Se Déconnecter</a>
    </nav>
    <div class="container mt-5">
        <h1 class="text-center">Ajouter une Demande</h1>
        
	        <% String message = (String) request.getAttribute("message"); %>
	    <% if (message != null) { %>
	        <div class="alert alert-success mt-3">
	            <%= message %>
	        </div>
	    <% } %>
        <form action="AjouterDemandeServlet" method="post" class="mt-4">
            <div class="mb-3">
                <label for="libelle" class="form-label">Description de la Demande</label>
                <input type="text" id="libelle" name="libelle" class="form-control" required>
            </div>
            <button type="submit" class="btn btn-primary">Ajouter</button>
        </form>
    </div>
</body>
</html>
