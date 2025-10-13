<%@ page import="models.Utlisateur, java.util.List, DAO.AjouterUtilisateurDAO" %>
<%
    Utlisateur utilisateur = (Utlisateur) request.getAttribute("utilisateur");
    if (utilisateur == null) {
%>
    <p>Utilisateur introuvable</p>
<%
        return;
    }
%>

<%

    List<Utlisateur> u = AjouterUtilisateurDAO.listerUtlisateurs();
    request.setAttribute("nombreUtilisateurs", u.size());
    request.setAttribute("contentPage", "ajouterUtilisateur.jsp");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Mettre à jour un utilisateur</title>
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
        <h1 class="text-center mb-4">Mettre à jour un utilisateur</h1>
        <form method="post" action="UpdateUtilisateurServlet">
            <input type="hidden" name="id" value="<%= utilisateur.getId_Util() %>">
            <div class="mb-3">
                <label for="nom" class="form-label">Nom</label>
                <input type="text" class="form-control" id="nom" name="nom" value="<%= utilisateur.getNom() %>" required>
            </div>
            <div class="mb-3">
                <label for="prenom" class="form-label">Prénom</label>
                <input type="text" class="form-control" id="prenom" name="prenom" value="<%= utilisateur.getPrenom() %>" required>
            </div>
            <div class="mb-3">
                <label for="email" class="form-label">Email</label>
                <input type="email" class="form-control" id="email" name="email" value="<%= utilisateur.getEmail() %>" required>
            </div>
            <div class="mb-3">
                <label for="tel" class="form-label">Téléphone</label>
                <input type="text" class="form-control" id="tel" name="tel" value="<%= utilisateur.getTel() %>" required>
            </div>
            <div class="mb-3">
                <label for="salaire" class="form-label">Salaire</label>
                <input type="number" step="0.01" class="form-control" id="salaire" name="salaire" value="<%= utilisateur.getSalaire() %>" required>
            </div>
            <div class="mb-3">
                <label for="adresse" class="form-label">Adresse</label>
                <input type="text" class="form-control" id="adresse" name="adresse" value="<%= utilisateur.getAdresse() %>" required>
            </div>
            <div class="mb-3">
                <label for="dateNaissance" class="form-label">Date de naissance</label>
                <input type="date" class="form-control" id="dateNaissance" name="dateNaissance" value="<%= utilisateur.getDate_Naissance() %>" required>
            </div>
            <div class="mb-3">
                <label for="dateEmbauche" class="form-label">Date d'embauche</label>
                <input type="date" class="form-control" id="dateEmbauche" name="dateEmbauche" value="<%= utilisateur.getDate_Embauche() %>" required>
            </div>
            <button type="submit" class="btn btn-success">Mettre à jour</button>
        </form>
    </div>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
