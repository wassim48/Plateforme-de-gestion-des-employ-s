

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

import DAO.DepartementDAO;

@WebServlet("/DeleteDepartementServlet")
public class DeleteDepartementServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public DeleteDepartementServlet() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
       
    	String idDepartParam = request.getParameter("id");
        if (idDepartParam != null && !idDepartParam.isEmpty()) {
            try {
                int idDepartement = Integer.parseInt(idDepartParam);
                try {
                    DepartementDAO.supprimerDepartement(idDepartement);
                	request.getRequestDispatcher("listDepartements").forward(request, response);
                } catch (SQLException e) {
                    e.printStackTrace();
                    response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Erreur lors de la suppression du département.");
                }

            } catch (NumberFormatException e) {
                e.printStackTrace();
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "ID Département invalide.");
            }
        } else {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "ID Département manquant.");
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}

