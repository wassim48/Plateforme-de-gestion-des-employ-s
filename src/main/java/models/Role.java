package models;

public class Role {
	
	private int Id_Role;
	private String Libelle;
	
	public Role(int id_Role, String libelle) {
		super();
		this.Id_Role = id_Role;
		this.Libelle = libelle;
	}

	public int getId_Role() {
		return Id_Role;
	}

	public void setId_Role(int id_Role) {
		Id_Role = id_Role;
	}

	public String getLibelle() {
		return Libelle;
	}

	public void setLibelle(String libelle) {
		Libelle = libelle;
	}
	
	
}
