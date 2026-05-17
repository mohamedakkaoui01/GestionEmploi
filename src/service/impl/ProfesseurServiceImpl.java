package service.impl;
import dao.ProfesseurDAO;
import dao.impl.ProfesseurDAOImpl;
import model.Professeur;
import service.ProfesseurService;
import java.util.List;
public class ProfesseurServiceImpl implements ProfesseurService {
    private ProfesseurDAO dao = new ProfesseurDAOImpl();
    public void ajouter(Professeur p) { dao.add(p); }
    public void modifier(Professeur p) { dao.update(p); }
    public void supprimer(int id) { dao.delete(id); }
    public Professeur trouverParId(int id) { return dao.findById(id); }
    public List<Professeur> listerTous() { return dao.findAll(); }
}
