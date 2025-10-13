import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import models.Departement;
import DAO.DepartementDAO;

import java.io.IOException;
import java.util.List;

@WebServlet("/listDepartements")
public class ListDepartementsServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public ListDepartementsServlet() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Récupérer la liste des départements
        List<Departement> departements = DepartementDAO.listerDepartements();
        
        // Log pour vérifier les départements récupérés
        System.out.println("Departements récupérés : " + departements.size());

        request.setAttribute("departements", departements);
        
        // Redirection vers la JSP pour afficher la liste
        request.getRequestDispatcher("listDepartements.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}