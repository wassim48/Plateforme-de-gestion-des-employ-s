package models;

public class Demande {
    private int id;
    private String Description;
    private String statut;
    
    
    public Demande(int id, String description, String statut) {
        this.id = id;
        this.Description = description;
        this.statut = statut;
    }
    
    
    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Demande() {}

    public Demande(String Description) {
        this.Description = Description;
    }

    public Demande(int id, String Description) {
        this.id = id;
        this.Description = Description;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescription() {
        return Description;
    }

    public void setDescription(String Description) {
        this.Description = Description;
    }
}
