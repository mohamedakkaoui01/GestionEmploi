package service.impl;
import dao.SalleDAO;
import dao.impl.SalleDAOImpl;
import model.Salle;
import service.SalleService;
import java.util.List;
public class SalleServiceImpl implements SalleService {
    private SalleDAO dao = new SalleDAOImpl();
    public void ajouter(Salle s) { dao.add(s); }
    public void modifier(Salle s) { dao.update(s); }
    public void supprimer(int id) { dao.delete(id); }
    public Salle trouverParId(int id) { return dao.findById(id); }
    public List<Salle> listerToutes() { return dao.findAll(); }
}
