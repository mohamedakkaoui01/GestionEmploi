package service;
import model.EmploiDuTemps;
import java.util.List;
public interface EmploiDuTempsService {
    void ajouter(EmploiDuTemps e);
    void modifier(EmploiDuTemps e);
    void supprimer(int id);
    EmploiDuTemps trouverParId(int id);
    List<EmploiDuTemps> listerTous();
    List<EmploiDuTemps> listerParClasse(int classeId);
    List<EmploiDuTemps> listerParProfesseur(int profId);
    List<EmploiDuTemps> listerParSalle(int salleId);
}
