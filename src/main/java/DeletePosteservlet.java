

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

import DAO.PosteDAO;

/**
 * Servlet implementation class DeletePosteservlet
 */
@WebServlet("/DeletePosteservlet")
public class DeletePosteservlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DeletePosteservlet() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {		
          String idPosteParam = request.getParameter("id");
        
            if (idPosteParam != null && !idPosteParam.isEmpty()) {
            try {
                int idPoste= Integer.parseInt(idPosteParam);

                // Appel de la méthode DAO pour supprimer l'utilisateur
                try {
					PosteDAO.supprimerPoste(idPoste);
		            request.getRequestDispatcher("ListePostesServlet").forward(request, response);
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}

                // Redirection vers la liste des utilisateurs après suppression
                
            } catch (NumberFormatException e) {
                e.printStackTrace();
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "ID Departemnt invalide");
            }
        } else {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "ID Departemnt manquant");
        }
	}

	

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
