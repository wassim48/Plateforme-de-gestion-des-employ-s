

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import models.Poste;
import java.io.IOException;
import DAO.PosteDAO;

@WebServlet("/AjouterPosteServlet")
public class AjouterPosteServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private PosteDAO posteDAO;
	
    public AjouterPosteServlet() {
        super();

    }
    
    @Override
    public void init() throws ServletException {
        // Initialiser DepartementDAO
    	posteDAO = new PosteDAO();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		request.getRequestDispatcher("ListePostesServlet").forward(request, response);
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
        String libelle = request.getParameter("libelle");
        
        if (libelle == null || libelle.trim().isEmpty()) {
            request.setAttribute("message", "Le libellé du département ne peut pas être vide.");
            request.getRequestDispatcher("ajouterPoste.jsp").forward(request, response);
            return;
        }

        Poste poste = new Poste(0, libelle); 
        posteDAO.ajouterPoste(poste);
        request.setAttribute("message", "Votre Poste est ajoutée avec succès!");
        request.getRequestDispatcher("AjouterPoste.jsp").forward(request, response);

	}

}
