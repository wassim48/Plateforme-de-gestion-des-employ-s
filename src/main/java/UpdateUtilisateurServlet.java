import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import DAO.UtlisateurDAO;
import models.Utlisateur;

@WebServlet("/UpdateUtilisateurServlet")
public class UpdateUtilisateurServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public UpdateUtilisateurServlet() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Récupérer l'ID de l'utilisateur depuis la requête
        String idParam = request.getParameter("id");
        
        if (idParam != null && !idParam.isEmpty()) {
            try {
                int idUtilisateur = Integer.parseInt(idParam);
                
                // Récupérer les détails de l'utilisateur via DAO
                Utlisateur utilisateur = UtlisateurDAO.getUtilisateurById(idUtilisateur);
                
                if (utilisateur != null) {
                    // Passer les informations de l'utilisateur à la JSP
                    request.setAttribute("utilisateur", utilisateur);
                    request.getRequestDispatcher("updateUtilisateur.jsp").forward(request, response);
                } else {
                    response.sendError(HttpServletResponse.SC_NOT_FOUND, "Utilisateur introuvable");
                }
            } catch (NumberFormatException e) {
                e.printStackTrace();
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "ID utilisateur invalide");
            }
        } else {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "ID utilisateur manquant");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Récupérer les paramètres du formulaire
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            String nom = request.getParameter("nom");
            String prenom = request.getParameter("prenom");
            String email = request.getParameter("email");
            String tel = request.getParameter("tel");
            double salaire = Double.parseDouble(request.getParameter("salaire"));
            String adresse = request.getParameter("adresse");
            String dateNaissance = request.getParameter("dateNaissance");
            String dateEmbauche = request.getParameter("dateEmbauche");
            
            // Mettre à jour l'utilisateur
            Utlisateur utilisateur = new Utlisateur(id, nom, prenom, email, tel, salaire, adresse, dateNaissance, dateEmbauche);
            boolean isUpdated = UtlisateurDAO.updateUtilisateur(utilisateur);
            
            if (isUpdated) {
                response.sendRedirect("ListerUtlisateurs");
            } else {
                response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Erreur lors de la mise à jour de l'utilisateur");
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Données invalides");
        }
    }
}
