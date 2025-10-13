package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import models.DbConnexion;
import models.Departement;
import models.Poste;
import models.Role;
import models.Utlisateur;

public class UtlisateurDAO {

	
	
	
	
	public static boolean RegisterUtilisateur(Utlisateur utilisateur) {
        boolean isRegistered = false;
        try (Connection conn = DbConnexion.getConnection()) {
            String sql = "INSERT INTO utilisateur (Nom, Prenom, Email, Tel, Adresse, Date_Naissance,Mots_De_Passe) VALUES (?, ?, ?, ?, ?, ?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, utilisateur.getNom());
            ps.setString(2, utilisateur.getPrenom());
            ps.setString(3, utilisateur.getEmail());
            ps.setString(4, utilisateur.getTel());
            ps.setString(5, utilisateur.getAdresse());
            ps.setString(6, utilisateur.getDate_Naissance());
            ps.setString(7, utilisateur.getMot_de_passe());

            
            
            int rowsAffected = ps.executeUpdate();
            if (rowsAffected > 0) {
                isRegistered = true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return isRegistered;
    }
	
	
	public static Integer LoginUtilisateur(Utlisateur utilisateur) {
	    Integer role = null; // Utilisez Integer pour permettre des valeurs nulles
	    String query = "SELECT Id_Role FROM utilisateur WHERE Email = ? AND Mots_De_Passe = ?";
	    try (Connection connection = DbConnexion.getConnection();
	         PreparedStatement ps = connection.prepareStatement(query)) {

	        ps.setString(1, utilisateur.getEmail());
	        ps.setString(2, utilisateur.getMot_de_passe());
	        try (ResultSet rs = ps.executeQuery()) {
	            if (rs.next()) {
	                role = rs.getInt("Id_Role"); // Récupérez le rôle en tant qu'entier
	            }
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return role; // Retourne null si l'authentification échoue
	}

	
	public static List<Utlisateur> listerUtlisateurs() {
	    List<Utlisateur> utilisateurs = new ArrayList<>();
	    String query = """
	        SELECT u.Id_Util, u.Nom, u.Prenom, u.Email, u.Tel, u.Salaire, u.Adresse, 
	               u.Date_Naissance, u.Date_Ambauche, r.Libelle AS RoleLibelle, 
	               p.Libelle AS PosteLibelle, d.Libelle AS DepartementLibelle
	        FROM utilisateur u
	        LEFT JOIN role r ON u.Id_Role = r.Id_Role
	        LEFT JOIN poste p ON u.Id_Poste = p.Id_Poste
	        LEFT JOIN departement d ON u.Id_Dep = d.Id_Dep
	    """;

	    try (Connection connection = DbConnexion.getConnection();
	         Statement statement = connection.createStatement();
	         ResultSet resultSet = statement.executeQuery(query)) {
	        
	        while (resultSet.next()) {
	            int id = resultSet.getInt("Id_Util");
	            String nom = resultSet.getString("Nom");
	            String prenom = resultSet.getString("Prenom");
	            String email = resultSet.getString("Email");
	            String tel = resultSet.getString("Tel");
	            double salaire = resultSet.getDouble("Salaire");
	            String adresse = resultSet.getString("Adresse");
	            String dateNaissance = resultSet.getString("Date_Naissance");
	            String dateEmbauche = resultSet.getString("Date_Ambauche");
	            String roleLibelle = resultSet.getString("RoleLibelle");
	            String posteLibelle = resultSet.getString("PosteLibelle");
	            String departementLibelle = resultSet.getString("DepartementLibelle");

	            Utlisateur utilisateur = new Utlisateur(id,nom,prenom,email,tel,salaire,adresse,dateNaissance,dateEmbauche);
	            utilisateur.setRoleLibelle(roleLibelle);
	            utilisateur.setPosteLibelle(posteLibelle);
	            utilisateur.setDepartementLibelle(departementLibelle);
	            
	            utilisateurs.add(utilisateur);
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return utilisateurs;
	}
	
	public static void supprimerUtilisateur(int idUtilisateur) {
	    String sql = "DELETE FROM utilisateur WHERE Id_Util = ?";
	    
	    try (Connection connection = DbConnexion.getConnection();
	         PreparedStatement ps = connection.prepareStatement(sql)) {
	        
	        ps.setInt(1, idUtilisateur);

	        int rowsDeleted = ps.executeUpdate();
	        if (rowsDeleted > 0) {
	            System.out.println("Utilisateur supprimé avec succès, ID : " + idUtilisateur);
	        } else {
	            System.out.println("Aucun utilisateur trouvé pour l'ID : " + idUtilisateur);
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}
	
	public static Utlisateur getUtilisateurById(int idUtilisateur) {
	    String query = """
	        SELECT Id_Util, Nom, Prenom, Email, Tel, Salaire, Adresse, Date_Naissance, Date_Ambauche
	        FROM utilisateur
	        WHERE Id_Util = ?
	    """;
	    try (Connection connection = DbConnexion.getConnection();
	         PreparedStatement ps = connection.prepareStatement(query)) {
	        
	        ps.setInt(1, idUtilisateur);
	        try (ResultSet resultSet = ps.executeQuery()) {
	            if (resultSet.next()) {
	                return new Utlisateur(
	                    resultSet.getInt("Id_Util"),
	                    resultSet.getString("Nom"),
	                    resultSet.getString("Prenom"),
	                    resultSet.getString("Email"),
	                    resultSet.getString("Tel"),
	                    resultSet.getDouble("Salaire"),
	                    resultSet.getString("Adresse"),
	                    resultSet.getString("Date_Naissance"),
	                    resultSet.getString("Date_Ambauche")
	                    
	                );
	            }
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return null;
	}
	
	
	public static boolean updateUtilisateur(Utlisateur utilisateur) {
	    String sql = """
	        UPDATE utilisateur
	        SET Nom = ?, Prenom = ?, Email = ?, Tel = ?, Salaire = ?, Adresse = ?, Date_Naissance = ?, Date_Ambauche = ?
	        WHERE Id_Util = ?
	    """;
	    try (Connection connection = DbConnexion.getConnection();
	         PreparedStatement ps = connection.prepareStatement(sql)) {
	        
	        ps.setString(1, utilisateur.getNom());
	        ps.setString(2, utilisateur.getPrenom());
	        ps.setString(3, utilisateur.getEmail());
	        ps.setString(4, utilisateur.getTel());
	        ps.setDouble(5, utilisateur.getSalaire());
	        ps.setString(6, utilisateur.getAdresse());
	        ps.setString(7, utilisateur.getDate_Naissance());
	        ps.setString(8, utilisateur.getDate_Embauche());
	        ps.setInt(9, utilisateur.getId_Util());

	        return ps.executeUpdate() > 0;
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return false;
	}
	
	
	public static List<Role> listerRoles() {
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
	
	public static List<Poste> listerPostes() {
        List<Poste> postes = new ArrayList<>();
        String query = "SELECT Id_Poste, Libelle FROM Poste";
        try (Connection connection = DbConnexion.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(query)) {
            
            while (resultSet.next()) {
            	int id = resultSet.getInt("Id_Poste");
                String libelle = resultSet.getString("Libelle");
                postes.add(new Poste (id, libelle));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return postes;
    }
	
	public static List<Departement> listerDepartements() {
        List<Departement> dep = new ArrayList<>();
        String query = "SELECT * FROM Departement";
        try (Connection connection = DbConnexion.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(query)) {
            
            while (resultSet.next()) {
                int id = resultSet.getInt("Id_Dep");
                String libelle = resultSet.getString("Libelle");
                dep.add(new Departement(id, libelle));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return dep;
    }

}
