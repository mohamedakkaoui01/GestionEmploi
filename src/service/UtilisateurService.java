package service;
import model.Utilisateur;
import java.util.List;
public interface UtilisateurService {
    void ajouter(Utilisateur u);
    void modifier(Utilisateur u);
    void supprimer(int id);
    Utilisateur trouverParId(int id);
    Utilisateur trouverParUsername(String username);
    List<Utilisateur> listerTous();
}
