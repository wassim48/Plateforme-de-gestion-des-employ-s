<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Connexion</title>
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha3/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        /* Ajout d'un style pour le body */
        body {
            background: linear-gradient(270deg, rgb(16, 13, 30), rgb(16, 13, 30)); /* Bleu clair */
        }
        /* Ajout d'un style pour le formulaire (card) */
        .form-card {
            background-color: #ffffff; /* Blanc */
            border-radius: 10px;
            box-shadow: 0 4px 8px rgba(0, 0, 0, 0.2);
            padding: 20px;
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
</head>
<body>
    <div class="container" style="margin-top: 150px;">
        <div class="row justify-content-center">
            <div class="col-md-6 col-lg-4">
                <div class="form-card">
                    <h2 class="text-center mb-4">Connexion</h2>
                    <% String message = (String) request.getAttribute("message"); %>
                    <% if (message != null) { %>
                        <div class="alert alert-success mt-3">
                            <%= message %>
                        </div>
                    <% } %>

                    <!-- Login Form -->
                    <form action="LoginServlet" method="post">
                        <!-- Email Field -->
                        <div class="mb-3">
                            <label for="email" class="form-label">Email :</label>
                            <input type="email" class="form-control" id="email" name="email" required placeholder="Entrez votre email">
                        </div>

                        <!-- Password Field -->
                        <div class="mb-3">
                            <label for="password" class="form-label">Mot de passe :</label>
                            <input type="password" class="form-control" id="password" name="password" required placeholder="Entrez votre mot de passe">
                        </div>

                        <!-- Error Message -->
                        <% 
                            String errorMessage = (String) request.getAttribute("errorMessage");
                            if (errorMessage != null) {
                                out.println("<div class='alert alert-danger'>" + errorMessage + "</div>");
                            }
                        %>

                        <!-- Submit Button -->
                        <div class="d-grid">
                            <button type="submit" class="btn buttons">Se connecter</button>
                        </div>

                        <!-- Links for Registration and Forgot Password -->
                        <div class="text-center mt-3">
                            <p>Pas encore inscrit? <a href="RegisterServlet">S'inscrire</a></p>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>

    <!-- Bootstrap JS -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
