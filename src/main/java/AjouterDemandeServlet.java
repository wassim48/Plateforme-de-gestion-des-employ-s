import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

import DAO.DemandeDAO;
import models.Demande;

@WebServlet("/AjouterDemandeServlet")
public class AjouterDemandeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public AjouterDemandeServlet() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.sendRedirect(request.getContextPath() + "/listerDemandeServlet");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String libelle = request.getParameter("libelle");

        if (libelle == null || libelle.trim().isEmpty()) {
            request.getSession().setAttribute("message", "Erreur : la description ne peut pas être vide.");
            request.getSession().setAttribute("messageType", "danger");
            response.sendRedirect(request.getContextPath() + "/AjouterDemandeForm.jsp");
            return;
        }

        Demande demande = new Demande(libelle);
        DemandeDAO demandeDAO = new DemandeDAO();
        demandeDAO.ajouterDemande(demande);

        request.getSession().setAttribute("message", "Votre demande a été ajoutée avec succès !");
        request.getSession().setAttribute("messageType", "success");

        response.sendRedirect(request.getContextPath() + "/listerDemandeServlet");
    }
}
