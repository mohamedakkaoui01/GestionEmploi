package service;
import model.Classe;
import java.util.List;
public interface ClasseService {
    void ajouter(Classe c);
    void modifier(Classe c);
    void supprimer(int id);
    Classe trouverParId(int id);
    List<Classe> listerTous();
}
