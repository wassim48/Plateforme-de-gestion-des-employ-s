package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import models.DbConnexion;
import models.Role;

public class RoleDAO {
	public void ajouterRole(Role role) throws SQLException {
        String sql = "INSERT INTO Role (Libelle) VALUES (?)";
        try (Connection connection = DbConnexion.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, role.getLibelle());
            statement.executeUpdate();
        }
    }

    public static List<Role> listerRole() {
        List<Role> role = new ArrayList<>();
        String query = "SELECT * FROM Role";
        
        try (Connection connection = DbConnexion.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(query)) {
            
            while (resultSet.next()) {
                int id = resultSet.getInt("Id_Role");
                String libelle = resultSet.getString("Libelle");
                role.add(new Role(id, libelle));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return role;
    }


    public static void supprimerRole(int id) throws SQLException {
        String sql = "DELETE FROM Role WHERE Id_Role = ?";
        try (Connection connection = DbConnexion.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.executeUpdate();
        }
    }
}
