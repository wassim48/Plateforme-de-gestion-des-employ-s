

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import models.Role;

import java.io.IOException;
import java.util.List;

import DAO.RoleDAO;

@WebServlet("/ListeRoleServlet")
public class ListeRoleServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    public ListeRoleServlet() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
		List<Role> role = RoleDAO.listerRole();
        System.out.println("Role récupérés : " + role.size());
        request.setAttribute("Role", role);
        request.getRequestDispatcher("listRole.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
