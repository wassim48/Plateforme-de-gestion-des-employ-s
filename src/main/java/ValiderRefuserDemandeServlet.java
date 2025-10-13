import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import models.Demande;

import java.io.IOException;
import java.util.List;

import DAO.DemandeDAO;

@WebServlet("/ValiderRefuserDemandeServlet")
public class ValiderRefuserDemandeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public ValiderRefuserDemandeServlet() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	DemandeDAO demandeDAO = new DemandeDAO();
        List<Demande> demandes = demandeDAO.getAllDemandes();
        request.setAttribute("demandes", demandes);
        request.getRequestDispatcher("ListerDemande.jsp").forward(request, response);
    }


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idParam = request.getParameter("id");
        String statut = request.getParameter("statut");

        if (idParam == null || idParam.isEmpty() || statut == null || statut.isEmpty()) {
            request.getSession().setAttribute("message", "Erreur : ID ou statut invalide.");
            request.getSession().setAttribute("messageType", "danger");
            response.sendRedirect(request.getContextPath() + "/ValiderRefuserDemandeServlet");
            return;
        }

        int idDemande;
        try {
            idDemande = Integer.parseInt(idParam);
        } catch (NumberFormatException e) {
            request.getSession().setAttribute("message", "Erreur : ID invalide.");
            request.getSession().setAttribute("messageType", "danger");
            response.sendRedirect(request.getContextPath() + "/ValiderRefuserDemandeServlet");
            return;
        }

        DemandeDAO demandeDAO = new DemandeDAO();
        boolean success = demandeDAO.updateStatutDemande(idDemande, statut);

        if (success) {
            request.getSession().setAttribute("message", "La demande a été " + ("Validée".equals(statut) ? "validée" : "refusée") + " avec succès.");
            request.getSession().setAttribute("messageType", "success");
        } else {
            request.getSession().setAttribute("message", "Erreur lors de la mise à jour du statut.");
            request.getSession().setAttribute("messageType", "danger");
        }

        response.sendRedirect(request.getContextPath() + "/ValiderRefuserDemandeServlet");
    }
}
