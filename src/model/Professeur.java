package model;

public class Professeur {
    private int id;
    private String nom;
    private String prenom;
    private String email;
    private String specialite;

    public Professeur() {}
    public Professeur(int id, String nom, String prenom, String email, String specialite) {
        this.id = id; this.nom = nom; this.prenom = prenom; this.email = email; this.specialite = specialite;
    }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getSpecialite() { return specialite; }
    public void setSpecialite(String specialite) { this.specialite = specialite; }
    @Override
    public String toString() { return nom + " " + (prenom != null ? prenom : ""); }
}
