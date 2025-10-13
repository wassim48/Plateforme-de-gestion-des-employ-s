package DAO;

import models.Departement;
import models.DbConnexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;



public class DepartementDAO {

    public void ajouterDepartement(Departement departement) throws SQLException {
        String sql = "INSERT INTO Departement (Libelle) VALUES (?)";
        try (Connection connection = DbConnexion.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, departement.getLibelle());
            statement.executeUpdate();
        }
    }

    public static List<Departement> listerDepartements() {
        List<Departement> departements = new ArrayList<>();
        String query = "SELECT * FROM Departement";
        
        try (Connection connection = DbConnexion.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(query)) {
            
            while (resultSet.next()) {
                int id = resultSet.getInt("Id_Dep");
                String libelle = resultSet.getString("Libelle");
                departements.add(new Departement(id, libelle));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return departements;
    }


    public static void supprimerDepartement(int id) throws SQLException {
        String sql = "DELETE FROM Departement WHERE Id_Dep = ?";
        try (Connection connection = DbConnexion.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.executeUpdate();
        }
    }

}