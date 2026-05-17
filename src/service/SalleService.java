package service;
import model.Salle;
import java.util.List;
public interface SalleService {
    void ajouter(Salle s);
    void modifier(Salle s);
    void supprimer(int id);
    Salle trouverParId(int id);
    List<Salle> listerToutes();
}
