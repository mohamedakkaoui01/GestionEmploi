package service;
import model.Professeur;
import java.util.List;
public interface ProfesseurService {
    void ajouter(Professeur p);
    void modifier(Professeur p);
    void supprimer(int id);
    Professeur trouverParId(int id);
    List<Professeur> listerTous();
}
