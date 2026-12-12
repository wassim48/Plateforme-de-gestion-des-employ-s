
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

import DAO.UtlisateurDAO;
import models.Utlisateur;


@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public RegisterServlet() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("Register.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String nom = request.getParameter("nom");
        String prenom = request.getParameter("prenom");
        String email = request.getParameter("email");
        String tel = request.getParameter("tel");
        String adresse = request.getParameter("adresse");
        String dateNaissance = request.getParameter("date_naissance");
	    String motDePasse = request.getParameter("motDePasse");
	    String confirmationMotDePasse = request.getParameter("confirmationMotDePasse");

        Utlisateur utilisateur = new Utlisateur();
        utilisateur.setNom(nom);
        utilisateur.setPrenom(prenom);
        utilisateur.setEmail(email);
        utilisateur.setTel(tel);
        utilisateur.setAdresse(adresse);
        utilisateur.setDate_Naissance(dateNaissance);
        utilisateur.setMot_de_passe(motDePasse);
        
	    if (motDePasse == null || motDePasse.isBlank() || !motDePasse.equals(confirmationMotDePasse)) {
	    	request.setAttribute("Error", "Les mots de passe sont différent!");
	        request.getRequestDispatcher("Register.jsp").forward(request, response);
            return;
	    }

        boolean isRegistered = UtlisateurDAO.RegisterUtilisateur(utilisateur);

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        if (isRegistered) {
        	request.setAttribute("message", "Votre enregistrement est passé avec succès, Attendez la validation !");
            request.getRequestDispatcher("LoginUtlisateur.jsp").forward(request, response);
        } else {
            out.println("<h3>Erreur lors de l'enregistrement.</h3>");
            out.println("<a href='Register.jsp'>Réessayer</a>");
        }
        
        
    }
}