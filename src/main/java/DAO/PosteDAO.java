package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import models.DbConnexion;
import models.Poste;

public class PosteDAO {
	
	public void ajouterPoste(Poste poste) {
        String sql = "INSERT INTO poste (Libelle) VALUES (?)";
        try (Connection connection = DbConnexion.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            
            ps.setString(1, poste.getLibelle());

            int rowsInserted = ps.executeUpdate();
            if (rowsInserted > 0) {
                System.out.println("Poste ajoutée avec succès !");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
    }
	public static List<Poste> listerPosts() {
        List<Poste> Poste = new ArrayList<>();
        String query = "SELECT * FROM Poste";
        
        try (Connection connection = DbConnexion.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(query)) {
            
            while (resultSet.next()) {
                int id = resultSet.getInt("Id_Poste");
                String libelle = resultSet.getString("Libelle");
                Poste.add(new Poste(id, libelle));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return Poste;
    }
	 public static void supprimerPoste(int id) throws SQLException {
	        String sql = "DELETE FROM Poste WHERE Id_Poste = ?";
	        try (Connection connection = DbConnexion.getConnection();
	             PreparedStatement statement = connection.prepareStatement(sql)) {
	            statement.setInt(1, id);
	            statement.executeUpdate();
	        }
	    }
	
	
}
