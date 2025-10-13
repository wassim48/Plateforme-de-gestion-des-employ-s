

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import models.Poste;

import java.io.IOException;
import java.util.List;

import DAO.PosteDAO;


@WebServlet("/ListePostesServlet")
public class ListePostesServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
    public ListePostesServlet() {
        super();
        
    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.getWriter().append("Served at: ").append(request.getContextPath());
    List<Poste> Poste = PosteDAO.listerPosts();
        
        // Log pour vérifier les départements récupérés
        System.out.println("Poste récupérés : " + Poste.size());

        request.setAttribute("Poste", Poste);
        
        // Redirection vers la JSP pour afficher la liste
        request.getRequestDispatcher("Listepostes.jsp").forward(request, response);
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
