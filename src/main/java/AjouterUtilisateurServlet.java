import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import models.DbConnexion;
import models.Utlisateur;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import DAO.AjouterUtilisateurDAO;

@WebServlet("/AjouterUtilisateurServlet")
public class AjouterUtilisateurServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public AjouterUtilisateurServlet() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        List<Utlisateur> utilisateurs = AjouterUtilisateurDAO.listerUtlisateurs();
        request.setAttribute("utlisateurs", utilisateurs);
        request.setAttribute("nombreUtilisateurs", utilisateurs.size());

        request.getRequestDispatcher("ajouterUtilisateur.jsp").forward(request, response);
    }


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Utlisateur> utilisateurs = AjouterUtilisateurDAO.listerUtlisateurs();

        for (Utlisateur utilisateur : utilisateurs) {
            int id = utilisateur.getId_Util();
            
            // Récupérer les valeurs modifiées depuis le formulaire
            String salaire = request.getParameter("salaire_"+id+"");
            String role = request.getParameter("role_" + id);
            String poste = request.getParameter("poste_" + id); 
            String dateAmbche = request.getParameter("dateEmbauche_"+id);
            
            
            utilisateur.setDate_Embauche(dateAmbche);

            System.out.println("DateAmbauche :"+dateAmbche);

            // Mettre à jour les champs modifiables uniquement si une valeur a été soumise
            if (salaire != null && !salaire.isEmpty()) {
                utilisateur.setSalaire(Double.parseDouble(salaire));
            }
            if (role != null && !role.isEmpty()) {
                utilisateur.setIdRole(Integer.parseInt(role));
            }

            // Check if the poste ID is valid before applying it
            if (poste != null && !poste.isEmpty()) {
                int posteId = Integer.parseInt(poste);
                if (!posteExiste(posteId)) {
                    throw new IllegalArgumentException("Poste ID invalide : " + posteId);
                }
                utilisateur.setIdPoste(posteId);  // Set the poste ID if valid
            }

            String departement = request.getParameter("departement_" + id);
            if (departement != null && !departement.isEmpty()) {
                utilisateur.setIdDepartement(Integer.parseInt(departement));
            }
            

            // Mise à jour dans la base de données
            AjouterUtilisateurDAO.mettreAJourUtilisateur(utilisateur);
        }

        // Redirection après mise à jour
        response.sendRedirect("ListerUtlisateurs");
        
    }


	public static boolean posteExiste(int posteId) {
	    String query = "SELECT COUNT(*) FROM poste WHERE Id_Poste = ?";
	    try (Connection connection = DbConnexion.getConnection();
	         PreparedStatement statement = connection.prepareStatement(query)) {
	        statement.setInt(1, posteId);
	        ResultSet rs = statement.executeQuery();
	        return rs.next() && rs.getInt(1) > 0;
	    } catch (SQLException e) {
	        e.printStackTrace();
	        return false;
	    }
	}

}