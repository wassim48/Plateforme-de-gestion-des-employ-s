import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import models.Departement;
import DAO.DepartementDAO;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/Ajouterdepartementservlet")
public class Ajouterdepartementservlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private DepartementDAO departementDAO;

    public Ajouterdepartementservlet() {
        super();
    }

    @Override
    public void init() throws ServletException {
        // Initialiser DepartementDAO
        departementDAO = new DepartementDAO();
    }

    // Méthode doGet (si vous avez besoin de gérer une requête GET)
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	request.getRequestDispatcher("listDepartements").forward(request, response);
    	
    }

    // Méthode doPost pour gérer l'ajout du département
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Récupérer le paramètre "Libelle" du formulaire
        String libelle = request.getParameter("Libelle");
        
        if (libelle == null || libelle.trim().isEmpty()) {
            // Si le libelle est vide ou null, envoyer un message d'erreur
            request.setAttribute("message", "Le libellé du département ne peut pas être vide.");
            request.getRequestDispatcher("ajouterDepartement.jsp").forward(request, response);
            return;
        }

        // Créer un objet Département avec l'id (qui sera automatiquement généré par la BDD) et le libellé
        Departement departement = new Departement(0, libelle); 

        try {
            // Ajouter le département dans la base de données
            departementDAO.ajouterDepartement(departement);
            // Ajouter un message de succès
            request.setAttribute("message", "Département ajouté avec succès !");
        } catch (SQLException e) {
            e.printStackTrace();
            // Ajouter un message d'erreur en cas d'exception
            request.setAttribute("message", "Erreur lors de l'ajout du département.");
        }

        // Rediriger vers la page des départements (par exemple, une vue qui liste tous les départements)
        request.getRequestDispatcher("listDepartements").forward(request, response);
    }
}