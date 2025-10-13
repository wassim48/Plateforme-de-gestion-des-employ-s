<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Enregistrement</title>
    
    <style type="text/css">
    
    body {
	    background: linear-gradient(270deg, rgb(16, 13, 30), rgb(16, 13, 30)); 
    }
        
    .buttons{
        background: linear-gradient(to right, #222a4a, #336ff0);
        color: white;
    }
	.buttons:hover {
	    background: linear-gradient(to right, #9e89e8, #69a7ed);
	    color: black;
	}
    </style>
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet" crossorigin="anonymous">

    
</head>
<body class="bg-light">
    <div class="container mt-5">
        <div class="row justify-content-center">
            <div class="col-md-6 col-lg-5">
                <!-- Card for Form -->
                <div class="card shadow-lg">
                    <div class="card-body p-4">
                        <h2 class="text-center mb-4">Enregistrement Utilisateur</h2>
                        <% String message = (String) request.getAttribute("Error"); %>
					    <% if (message != null) { %>
					        <div class="alert alert-danger mt-3">
					            <%= message %>
					        </div>
					    <% } %>

                        <!-- Registration Form -->
                        <form action="RegisterServlet" method="post">
                            <!-- Nom Field -->
                            <div class="mb-3">
                                <label for="nom" class="form-label">Nom :</label>
                                <input type="text" class="form-control" id="nom" name="nom" required placeholder="Entrez votre nom">
                            </div>

                            <!-- Prenom Field -->
                            <div class="mb-3">
                                <label for="prenom" class="form-label">Prénom :</label>
                                <input type="text" class="form-control" id="prenom" name="prenom" required placeholder="Entrez votre prénom">
                            </div>

                            <!-- Email Field -->
                            <div class="mb-3">
                                <label for="email" class="form-label">Email :</label>
                                <input type="email" class="form-control" id="email" name="email" required placeholder="Entrez votre email">
                            </div>

                            <!-- Tel Field -->
                            <div class="mb-3">
                                <label for="tel" class="form-label">Téléphone :</label>
                                <input type="tel" class="form-control" id="tel" name="tel" required placeholder="Entrez votre téléphone">
                            </div>

                            <!-- Adresse Field -->
                            <div class="mb-3">
                                <label for="adresse" class="form-label">Adresse :</label>
                                <input type="text" class="form-control" id="adresse" name="adresse" required placeholder="Entrez votre adresse">
                            </div>

                            <!-- Date de Naissance Field -->
                            <div class="mb-3">
                                <label for="date_naissance" class="form-label">Date de Naissance :</label>
                                <input type="date" class="form-control" id="date_naissance" name="date_naissance" required>
                            </div>

                            <!-- Mot de Passe Field -->
                            <div class="mb-3">
                                <label for="motDePasse" class="form-label">Mot de Passe :</label>
                                <input type="password" id="motDePasse" name="motDePasse" class="form-control" required>
                            </div>

                            <!-- Confirmation Mot de Passe Field -->
                            <div class="mb-3">
                                <label for="confirmationMotDePasse" class="form-label">Confirmer le Mot de Passe :</label>
                                <input type="password" id="confirmationMotDePasse" name="confirmationMotDePasse" class="form-control" required>
                            </div>

                            <!-- Submit Button -->
                            <div class="d-grid">
                                <button type="submit" class="btn buttons">S'enregistrer</button>
                            </div>

                            <!-- Link to Login -->
                            <div class="text-center mt-3">
                                <p>Déjà inscrit? <a href="LoginServlet">Se connecter</a></p>
                            </div>
                        </form>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <!-- Bootstrap JS -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/js/bootstrap.bundle.min.js" crossorigin="anonymous"></script>
</body>
</html>