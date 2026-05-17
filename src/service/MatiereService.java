package service;
import model.Matiere;
import java.util.List;
public interface MatiereService {
    void ajouter(Matiere m);
    void modifier(Matiere m);
    void supprimer(int id);
    Matiere trouverParId(int id);
    List<Matiere> listerTous();
}
