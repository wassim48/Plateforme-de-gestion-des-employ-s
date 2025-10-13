import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

import DAO.DemandeDAO;

@WebServlet("/DeleteDemandeServlet")
public class DeleteDemandeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public DeleteDemandeServlet() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idDemandeParam = request.getParameter("id");

        if (idDemandeParam != null && !idDemandeParam.isEmpty()) {
            try {
                int idDemande = Integer.parseInt(idDemandeParam);
                try {
                    DemandeDAO.supprimerDemande(idDemande);
                    response.sendRedirect("listerDemandeServlet");
                } catch (SQLException e) {
                    e.printStackTrace();
                    response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error while deleting demande");
                }

            } catch (NumberFormatException e) {
                e.printStackTrace();
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid Demande ID");
            }
        } else {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Demande ID missing");
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}
