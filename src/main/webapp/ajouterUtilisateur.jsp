<%@ page language="java" import='DAO.AjouterUtilisateurDAO,models.Utlisateur, DAO.UtlisateurDAO, java.util.List,models.Poste,models.Departement,models.Role' contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<%

    List<Utlisateur> u = AjouterUtilisateurDAO.listerUtlisateurs();
    request.setAttribute("nombreUtilisateurs", u.size());
    request.setAttribute("contentPage", "ajouterUtilisateur.jsp");
%>
<html>
<head>
    <meta charset="UTF-8">
    <title>Gestion des Utilisateurs</title>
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

        h2 {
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
        /* Centrage du conteneur */
		.mb-3 {
		    margin-bottom: 1rem; /* Espacement inférieur */
		}
		
		/* Alignement flexible */
		.d-flex {
		    display: flex;
		}
		
		.justify-content-center {
		    justify-content: center; /* Centre horizontalement */
		}
		
		/* Bouton de mise à jour */
		.btn {
		    display: inline-block;
		    font-weight: 400;
		    text-align: center;
		    text-decoration: none;
		    vertical-align: middle;
		    cursor: pointer;
		    border: 1px solid transparent;
		    padding: 0.5rem 1rem;
		    font-size: 1rem;
		    line-height: 1.5;
		    border-radius: 0.375rem;
		    transition: all 0.2s;
		}
		
		.btn-success {
		    color: #fff;
		    background-color: #28a745;
		    border-color: #28a745;
		}
		
		.btn-success:hover {
		    background-color: #218838;
		    border-color: #1e7e34;
		}
		
		/* Boutons personnalisés */
		.buttons {
		    box-shadow: 0px 4px 6px rgba(0, 0, 0, 0.1); /* Ombre légère */
		    font-size: 1.1rem; /* Taille légèrement plus grande */
		    padding: 0.7rem 1.5rem; /* Espacement interne accru */
		}
		
		.buttons:hover {
		    transform: translateY(-2px); /* Légère élévation au survol */
		    box-shadow: 0px 6px 8px rgba(0, 0, 0, 0.15); /* Accentuation de l'ombre */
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


    <h2>Liste des utilisateurs non validé:</h2>

    <!-- Formulaire pour mettre à jour les utilisateurs -->
    <form action="AjouterUtilisateurServlet" method="POST">

        <div class="container mt-5">
            <table class="table table-striped table-hover">
                <thead class="table-dark mb-3">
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
                    </tr>
                </thead>
                <tbody>
    <% 
    List<Utlisateur> utilisateurs = (List<Utlisateur>) request.getAttribute("utlisateurs");
    if (utilisateurs == null) {
        out.println("<p>La liste des utilisateurs est nulle.</p>");
    } else if (utilisateurs.isEmpty()) {
        out.println("<p>Aucun utilisateur trouvé.</p>");
    } else { %>
        <% for (Utlisateur utilisateur : utilisateurs) { %>
        <tr>
            <td hidden><input type="hidden" name="id_utilisateur" value="<%= utilisateur.getId_Util() %>"></td>
            <td><%= utilisateur.getNom() %></td>
            <td><%= utilisateur.getPrenom() %></td>
            <td><%= utilisateur.getEmail() %></td>
            <td><%= utilisateur.getTel() %></td>
			<td>
			    <input type="number" name="salaire_<%= utilisateur.getId_Util() %>" 
			           value="<%= utilisateur.getSalaire() %>" step="0.5">
			</td>
            <td><%= utilisateur.getAdresse() %></td>
            <td><%= utilisateur.getDate_Naissance() %></td>
            <td>
           		<input type="date" class="form-control" name="dateEmbauche_<%= utilisateur.getId_Util() %>" value="<%= utilisateur.getDate_Embauche() %>"> 
            </td>
            <td>
                <select name="role_<%= utilisateur.getId_Util() %>" class="form-select">
                    <option value="" selected>-- Sélectionner --</option>
                    <% 
                    List<Role> roles = UtlisateurDAO.listerRoles();
                    for (Role role : roles) { 
                        boolean selected = role.getId_Role() == utilisateur.getIdRole();
                    %>
                    <option value="<%= role.getId_Role() %>" <%= selected ? "selected" : "" %> ><%= role.getLibelle() %></option>
                    <% } %>
                    
                </select>
                
            </td>
            <td>
	            <select name="poste_<%= utilisateur.getId_Util() %>" class="form-select">
				    <option value="" selected>-- Sélectionner --</option>
				    <% 
				    List<Poste> postes = UtlisateurDAO.listerPostes();
				    for (Poste poste : postes) { 
				        boolean selected = poste.getId_Poste() == utilisateur.getIdPoste();
				    %>
				    <option value="<%= poste.getId_Poste() %>" <%= selected ? "selected" : "" %>><%= poste.getLibelle() %></option>
				    <% } %>
				</select>
			</td>
            <td>
                <select name="departement_<%= utilisateur.getId_Util() %>" class="form-select">
                    <option value="" selected>-- Sélectionner --</option>
                    <% 
                    List<Departement> departements = UtlisateurDAO.listerDepartements();
                    for (Departement dep : departements) { 
                        boolean selected = dep.getId_Dep() == utilisateur.getIdDepartement();
                    %>
                    <option value="<%= dep.getId_Dep() %>" <%= selected ? "selected" : "" %>><%= dep.getLibelle() %></option>
                    <% } %>
                </select>
            </td>
        </tr>
        <% } %>
    <% } %>
</tbody>

            </table>
        </div>

        <div class="mb-3 d-flex justify-content-center">
            <button type="submit" class="btn btn-success buttons">Mettre à jour les utilisateurs</button>
        </div>
    </form>
    

</body>

</html>