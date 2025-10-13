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

public class AjouterUtilisateurDAO {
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
	        WHERE u.Id_Role IS NULL AND u.Id_Poste IS NULL AND u.Id_Dep IS NULL AND u.Salaire IS NULL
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

	public static boolean mettreAJourUtilisateur(Utlisateur utilisateur) {
	    String query = " UPDATE utilisateur SET Salaire=?,Date_Ambauche=? ,Id_Role=?,Id_Poste=?,Id_Dep=?  WHERE Id_Util= ?";
	    try (Connection connection = DbConnexion.getConnection();
	         PreparedStatement statement = connection.prepareStatement(query)) {

	        statement.setDouble(1, utilisateur.getSalaire());
	        statement.setString(2, utilisateur.getDate_Embauche());
	        statement.setInt(3, utilisateur.getIdRole());
	        statement.setInt(4, utilisateur.getIdPoste());
	        statement.setInt(5, utilisateur.getIdDepartement());
	        statement.setInt(6, utilisateur.getId_Util());

	        int rowsUpdated = statement.executeUpdate();
	        return rowsUpdated > 0;
	    } catch (SQLException e) {
	        e.printStackTrace();
	        return false;
	    }
	}
}
