import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import models.Utlisateur;

import java.io.IOException;
import java.util.List;


import DAO.UtlisateurDAO;


@WebServlet("/ListerUtlisateurs")
public class ListerUtlisateurs extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
    public ListerUtlisateurs() {
        super();
        // TODO Auto-generated constructor stub
    }
    

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		 List<Utlisateur> utlisateurs = UtlisateurDAO.listerUtlisateurs();
	        request.setAttribute("utlisateurs", utlisateurs);

	        // Redirection vers la JSP pour afficher la liste
	        request.getRequestDispatcher("listerUtilisateur.jsp").forward(request, response);	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}