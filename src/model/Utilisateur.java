package model;

public class Utilisateur {
    private int id;
    private String username;
    private String password;
    private String role;
    private Integer professeurId;
    private Integer classeId;
    private String nomAffichage;

    public Utilisateur() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public Integer getProfesseurId() { return professeurId; }
    public void setProfesseurId(Integer professeurId) { this.professeurId = professeurId; }
    public Integer getClasseId() { return classeId; }
    public void setClasseId(Integer classeId) { this.classeId = classeId; }
    public String getNomAffichage() { return nomAffichage; }
    public void setNomAffichage(String nomAffichage) { this.nomAffichage = nomAffichage; }

    public boolean isAdmin() { return "ADMIN".equals(role); }
    public boolean isProfesseur() { return "PROFESSEUR".equals(role); }
    public boolean isEtudiant() { return "ETUDIANT".equals(role); }
}

