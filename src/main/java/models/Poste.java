package models;

public class Poste {
	
	private int Id_Poste;
	private String Libelle;

	
	
	public Poste(int Id_Poste, String Libelle) {
		super();
		this.Id_Poste = Id_Poste;
		this.Libelle = Libelle;
	}


	public Poste(String Libelle) {
		// TODO Auto-generated constructor stub
	}


	public int getId_Poste() {
		return Id_Poste;
	}


	public void setId_Poste(int Id_Poste) {
		this.Id_Poste = Id_Poste;
	}


	public String getLibelle() {
		return Libelle;
	}


	public void setLibelle(String Libelle) {
		this.Libelle = Libelle;
	}
	
	

}
