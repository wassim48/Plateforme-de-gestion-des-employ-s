

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import models.Utlisateur;

import java.io.IOException;
import java.io.PrintWriter;

import DAO.UtlisateurDAO;

/**
 * Servlet implementation class LoginServlet
 */
@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public LoginServlet() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	request.getRequestDispatcher("LoginUtlisateur.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        Utlisateur utilisateur = new Utlisateur();
        utilisateur.setEmail(email);
        utilisateur.setMot_de_passe(password);

        Integer role = UtlisateurDAO.LoginUtilisateur(utilisateur);

        if (role != null) {
            if (role == 1) { 
                response.sendRedirect("ListerUtlisateurs");
            } else if (role == 2) { 
                response.sendRedirect("AjouterDemandeServlet");
            } else {
                response.setContentType("text/html");
                PrintWriter out = response.getWriter();
                out.println("<h3>Rôle inconnu. Veuillez contacter l'administrateur.</h3>");
            }
        }
    }
}