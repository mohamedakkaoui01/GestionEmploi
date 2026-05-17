package service.impl;
import dao.MatiereDAO;
import dao.impl.MatiereDAOImpl;
import model.Matiere;
import service.MatiereService;
import java.util.List;
public class MatiereServiceImpl implements MatiereService {
    private MatiereDAO dao = new MatiereDAOImpl();
    public void ajouter(Matiere m) { dao.add(m); }
    public void modifier(Matiere m) { dao.update(m); }
    public void supprimer(int id) { dao.delete(id); }
    public Matiere trouverParId(int id) { return dao.findById(id); }
    public List<Matiere> listerTous() { return dao.findAll(); }
}
