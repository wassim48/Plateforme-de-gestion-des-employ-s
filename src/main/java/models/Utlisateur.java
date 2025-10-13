package models;

public class Utlisateur {

	private int Id_Util ;
	private String Nom;
	private String Prenom;
	private String Email;
	private String Tel;
	private Double Salaire;
	private String Adresse;
	private String Date_Naissance;
	private String Date_Embauche;
	private String Mot_de_passe;
	private String roleLibelle;
	private String posteLibelle;
	private String departementLibelle;
	private int idRole;
	private int idPoste;
	private int idDepartement;
	
	public Utlisateur() {}

    
	
	public Utlisateur(int id_Util, String nom, String prenom, String email, String tel, Double salaire, String adresse,
			String date_Naissance, String date_Embauche, String mot_de_passe) {
		super();
		Id_Util = id_Util;
		Nom = nom;
		Prenom = prenom;
		Email = email;
		Tel = tel;
		Salaire = salaire;
		Adresse = adresse;
		Date_Naissance = date_Naissance;
		Date_Embauche = date_Embauche;
		Mot_de_passe = mot_de_passe;
	}



	public Utlisateur(String nom2, String prenom2, String email2, String tel2, double salaire2, String adresse2,
			String dateNaissance, String dateEmbauche) {

		Nom = nom2;
		Prenom = prenom2;
		Email = email2;
		Tel = tel2;
		Salaire = salaire2;
		Adresse = adresse2;
		Date_Naissance = dateNaissance;
		Date_Embauche = dateEmbauche;
	}






	public Utlisateur(int id, String nom2, String prenom2, String email2, String tel2, double salaire2, String adresse2,
			String dateNaissance, String dateEmbauche) {
		
		Id_Util = id;
		Nom = nom2;
		Prenom = prenom2;
		Email = email2;
		Tel = tel2;
		Salaire = salaire2;
		Adresse = adresse2;
		Date_Naissance = dateNaissance;
		Date_Embauche = dateEmbauche;
	}



	public Utlisateur(String nom2, String prenom2, String email2, String tel2, double double1, String adresse2,
			String dateNaissance, String dateEmbauche, String motDePasse) {
		// TODO Auto-generated constructor stub
	}



	public Utlisateur(int int1, String string, String string2, String string3, String string4, double double1,
			String string5, String string6, String string7, int int2, int int3, int int4) {
		// TODO Auto-generated constructor stub
	}


	public Utlisateur(int id, double salaire2, int posteId, int roleId, int departementId) {
		// TODO Auto-generated constructor stub
		Id_Util = id;
		Salaire = salaire2;
		idPoste = posteId;
		idRole = roleId;
		idDepartement = departementId;
		
	}



	public int getId_Util() {
		return Id_Util;
	}
	public void setId_Util(int id_Util) {
		Id_Util = id_Util;
	}
	public String getNom() {
		return Nom;
	}
	public void setNom(String nom) {
		Nom = nom;
	}
	public String getPrenom() {
		return Prenom;
	}
	public void setPrenom(String prenom) {
		Prenom = prenom;
	}
	public String getEmail() {
		return Email;
	}
	public void setEmail(String email) {
		Email = email;
	}
	public String getTel() {
		return Tel;
	}
	public void setTel(String tel) {
		Tel = tel;
	}
	public Double getSalaire() {
		return Salaire;
	}
	public void setSalaire(Double salaire) {
		Salaire = salaire;
	}
	public String getAdresse() {
		return Adresse;
	}
	public void setAdresse(String adresse) {
		Adresse = adresse;
	}
	public String getDate_Naissance() {
		return Date_Naissance;
	}
	public void setDate_Naissance(String dateNaissance) {
		Date_Naissance = dateNaissance;
	}
	public String getDate_Embauche() {
		return Date_Embauche;
	}
	public void setDate_Embauche(String dateEmbauche) {
		Date_Embauche = dateEmbauche;
	}
	public String getMot_de_passe() {
		return Mot_de_passe;
	}
	public void setMot_de_passe(String mot_de_passe) {
		Mot_de_passe = mot_de_passe;
	}
	
	public String getRoleLibelle() {
	    return roleLibelle;
	}

	public void setRoleLibelle(String roleLibelle) {
	    this.roleLibelle = roleLibelle;
	}

	public String getPosteLibelle() {
	    return posteLibelle;
	}

	public void setPosteLibelle(String posteLibelle) {
	    this.posteLibelle = posteLibelle;
	}

	public String getDepartementLibelle() {
	    return departementLibelle;
	}

	public void setDepartementLibelle(String departementLibelle) {
	    this.departementLibelle = departementLibelle;
	}



	
	public int getIdSalaire() {
		// TODO Auto-generated method stub
		return 0;
	}
	
	public int getIdRole() {
	    return idRole;
	}

	public void setIdRole(int idRole) {
	    this.idRole = idRole;
	}

	public int getIdPoste() {
	    return idPoste;
	}

	public void setIdPoste(int idPoste) {
	    this.idPoste = idPoste;
	}

	public int getIdDepartement() {
	    return idDepartement;
	}

	public void setIdDepartement(int idDepartement) {
	    this.idDepartement = idDepartement;
	}
	
}