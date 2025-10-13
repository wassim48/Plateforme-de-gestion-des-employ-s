import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import DAO.UtlisateurDAO;

@WebServlet("/DeleteUtilisateurServlet")
public class DeleteUtilisateurServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public DeleteUtilisateurServlet() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Récupérer l'ID de l'utilisateur depuis les paramètres de la requête
        String idUtilisateurParam = request.getParameter("id");
        
        if (idUtilisateurParam != null && !idUtilisateurParam.isEmpty()) {
            try {
                int idUtilisateur = Integer.parseInt(idUtilisateurParam);

                // Appel de la méthode DAO pour supprimer l'utilisateur
                UtlisateurDAO.supprimerUtilisateur(idUtilisateur);

                // Redirection vers la liste des utilisateurs après suppression
                response.sendRedirect("ListerUtlisateurs");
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
        doGet(request, response);
    }
}
