package service.impl;
import dao.EmploiDuTempsDAO;
import dao.impl.EmploiDuTempsDAOImpl;
import model.EmploiDuTemps;
import service.EmploiDuTempsService;
import java.util.List;
public class EmploiDuTempsServiceImpl implements EmploiDuTempsService {
    private EmploiDuTempsDAO dao = new EmploiDuTempsDAOImpl();
    public void ajouter(EmploiDuTemps e) { dao.add(e); }
    public void modifier(EmploiDuTemps e) { dao.update(e); }
    public void supprimer(int id) { dao.delete(id); }
    public EmploiDuTemps trouverParId(int id) { return dao.findById(id); }
    public List<EmploiDuTemps> listerTous() { return dao.findAll(); }
    public List<EmploiDuTemps> listerParClasse(int classeId) { return dao.findByClasse(classeId); }
    public List<EmploiDuTemps> listerParProfesseur(int profId) { return dao.findByProfesseur(profId); }
    public List<EmploiDuTemps> listerParSalle(int salleId) { return dao.findBySalle(salleId); }
}
