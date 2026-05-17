package service.impl;
import dao.ClasseDAO;
import dao.impl.ClasseDAOImpl;
import model.Classe;
import service.ClasseService;
import java.util.List;
public class ClasseServiceImpl implements ClasseService {
    private ClasseDAO dao = new ClasseDAOImpl();
    public void ajouter(Classe c) { dao.add(c); }
    public void modifier(Classe c) { dao.update(c); }
    public void supprimer(int id) { dao.delete(id); }
    public Classe trouverParId(int id) { return dao.findById(id); }
    public List<Classe> listerTous() { return dao.findAll(); }
}
