package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import models.DbConnexion;
import models.Demande;


public class DemandeDAO {

    public void ajouterDemande(Demande demande) {
        String sql = "INSERT INTO demande (Description) VALUES (?)";
        try (Connection connection = DbConnexion.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            
            ps.setString(1, demande.getDescription());

            int rowsInserted = ps.executeUpdate();
            if (rowsInserted > 0) {
                System.out.println("Demande ajoutée avec succès !");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public static List<Demande> listerDemande() {
        List<Demande> dm = new ArrayList<>();
        String query = "SELECT * FROM demande";
        try (Connection connection = DbConnexion.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(query)) {
            
            while (resultSet.next()) {
                int id = resultSet.getInt("Id_Dem");
                String libelle = resultSet.getString("Description");
                dm.add(new Demande(id, libelle));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return dm;
    }
    
    public static void supprimerDemande(int id) throws SQLException {
        String sql = "DELETE FROM demande WHERE Id_Dem = ?";
        try (Connection connection = DbConnexion.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.executeUpdate();
        }
    }
    
    public static void validerDemande(int id) {
        try (Connection conn = DbConnexion.getConnection()) {
            String sql = "UPDATE demandes SET statut = 'Validée' WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void refuserDemande(int id) {
        try (Connection conn = DbConnexion.getConnection()) {
            String sql = "UPDATE demandes SET statut = 'Refusée' WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public List<Demande> getAllDemandes() {
        List<Demande> dm = new ArrayList<>();
        String query = "SELECT * FROM demande"; // Assurez-vous que le champ `statut` est dans la table
        try (Connection connection = DbConnexion.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(query)) {

            while (resultSet.next()) {
                int id = resultSet.getInt("Id_Dem");
                String libelle = resultSet.getString("Description");
                String statut = resultSet.getString("statut"); // Récupérer le statut
                System.out.println("Demande ID: " + id + ", Statut: " + statut); // Debug
                Demande demande = new Demande(id, libelle, statut); // Assurez-vous que le constructeur prend en charge le statut
                dm.add(demande);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return dm;
    }


    
    public boolean updateStatutDemande(int idDemande, String statut) {
        String sql = "UPDATE demande SET statut = ? WHERE Id_Dem = ?";
        try (Connection connection = DbConnexion.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            
            statement.setString(1, statut);
            statement.setInt(2, idDemande);
            
            int rowsUpdated = statement.executeUpdate();
            return rowsUpdated > 0; 
        } catch (SQLException e) {
            e.printStackTrace(); 
            return false;  
        }
    }

}
