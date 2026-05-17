package model;

public class EmploiDuTemps {
    private int id;
    private int classeId;
    private int matiereId;
    private int professeurId;
    private int salleId;
    private String jour;
    private int creneauId;

    private String classeNom;
    private String matiereNom;
    private String professeurNom;
    private String salleNumero;
    private String creneauLibelle;

    public EmploiDuTemps() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getClasseId() { return classeId; }
    public void setClasseId(int classeId) { this.classeId = classeId; }
    public int getMatiereId() { return matiereId; }
    public void setMatiereId(int matiereId) { this.matiereId = matiereId; }
    public int getProfesseurId() { return professeurId; }
    public void setProfesseurId(int professeurId) { this.professeurId = professeurId; }
    public int getSalleId() { return salleId; }
    public void setSalleId(int salleId) { this.salleId = salleId; }
    public String getJour() { return jour; }
    public void setJour(String jour) { this.jour = jour; }
    public int getCreneauId() { return creneauId; }
    public void setCreneauId(int creneauId) { this.creneauId = creneauId; }

    public String getClasseNom() { return classeNom; }
    public void setClasseNom(String classeNom) { this.classeNom = classeNom; }
    public String getMatiereNom() { return matiereNom; }
    public void setMatiereNom(String matiereNom) { this.matiereNom = matiereNom; }
    public String getProfesseurNom() { return professeurNom; }
    public void setProfesseurNom(String professeurNom) { this.professeurNom = professeurNom; }
    public String getSalleNumero() { return salleNumero; }
    public void setSalleNumero(String salleNumero) { this.salleNumero = salleNumero; }
    public String getCreneauLibelle() { return creneauLibelle; }
    public void setCreneauLibelle(String creneauLibelle) { this.creneauLibelle = creneauLibelle; }
}
