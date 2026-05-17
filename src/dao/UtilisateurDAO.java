package dao;

import model.Utilisateur;
import java.util.List;
public interface UtilisateurDAO {
    void add(Utilisateur u);
    void update(Utilisateur u);
    void delete(int id);
    Utilisateur findById(int id);
    Utilisateur findByUsername(String username);
    List<Utilisateur> findAll();
}
