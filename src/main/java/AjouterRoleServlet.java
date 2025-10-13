

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import models.Role;

import java.io.IOException;
import java.sql.SQLException;

import DAO.RoleDAO;

@WebServlet("/AjouterRoleServlet")
public class AjouterRoleServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private RoleDAO roleDAO;
       
    public AjouterRoleServlet() {
        super();

    }
    
    @Override
    public void init() throws ServletException {
        // Initialiser DepartementDAO
        roleDAO = new RoleDAO();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	request.getRequestDispatcher("listRoleServlet").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String libelle = request.getParameter("Libelle");
        
        if (libelle == null || libelle.trim().isEmpty()) {
            request.setAttribute("message", "Le libellé du role ne peut pas être vide.");
            request.getRequestDispatcher("ajouteRole.jsp").forward(request, response);
            return;
        }

        Role role = new Role(0, libelle); 

        try {
            roleDAO.ajouterRole(role);
            request.setAttribute("message", "Role ajouté avec succès !");
        } catch (SQLException e) {
            e.printStackTrace();
            request.setAttribute("message", "Erreur lors de l'ajout du role.");
        }

        request.getRequestDispatcher("listRoleServlet").forward(request, response);
	}

}
