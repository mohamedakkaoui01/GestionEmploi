package service.impl;
import dao.UtilisateurDAO;
import dao.impl.UtilisateurDAOImpl;
import model.Utilisateur;
import service.UtilisateurService;
import java.util.List;
public class UtilisateurServiceImpl implements UtilisateurService {
    private UtilisateurDAO dao = new UtilisateurDAOImpl();
    public void ajouter(Utilisateur u) { dao.add(u); }
    public void modifier(Utilisateur u) { dao.update(u); }
    public void supprimer(int id) { dao.delete(id); }
    public Utilisateur trouverParId(int id) { return dao.findById(id); }
    public Utilisateur trouverParUsername(String username) { return dao.findByUsername(username); }
    public List<Utilisateur> listerTous() { return dao.findAll(); }
}
