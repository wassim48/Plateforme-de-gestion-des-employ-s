package models;

public class Departement {
	
	private int Id_Dep;
	private String Libelle;
	
	public Departement(int id_Dep, String libelle) {
		super();
		Id_Dep = id_Dep;
		Libelle = libelle;
	}
	
	public int getId_Dep() {
		return Id_Dep;
	}
	public void setId_Dep(int id_Dep) {
		Id_Dep = id_Dep;
	}
	public String getLibelle() {
		return Libelle;
	}
	public void setLibelle(String libelle) {
		Libelle = libelle;
	}

	
}
