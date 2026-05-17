package model;

public class Classe {
    private int id;
    private String nom;
    private String niveau;
    private String filiere;

    public Classe() {}
    public Classe(int id, String nom, String niveau, String filiere) {
        this.id = id; this.nom = nom; this.niveau = niveau; this.filiere = filiere;
    }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getNiveau() { return niveau; }
    public void setNiveau(String niveau) { this.niveau = niveau; }
    public String getFiliere() { return filiere; }
    public void setFiliere(String filiere) { this.filiere = filiere; }
    @Override
    public String toString() { return nom + " (" + niveau + ")"; }
}
