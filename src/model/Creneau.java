package model;

import java.time.LocalTime;

public class Creneau {
    private int id;
    private LocalTime heureDebut;
    private LocalTime heureFin;
    private String libelle;

    public Creneau() {}
    public Creneau(int id, LocalTime heureDebut, LocalTime heureFin, String libelle) {
        this.id = id; this.heureDebut = heureDebut; this.heureFin = heureFin; this.libelle = libelle;
    }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public LocalTime getHeureDebut() { return heureDebut; }
    public void setHeureDebut(LocalTime heureDebut) { this.heureDebut = heureDebut; }
    public LocalTime getHeureFin() { return heureFin; }
    public void setHeureFin(LocalTime heureFin) { this.heureFin = heureFin; }
    public String getLibelle() { return libelle; }
    public void setLibelle(String libelle) { this.libelle = libelle; }
    @Override
    public String toString() { return libelle; }
}
