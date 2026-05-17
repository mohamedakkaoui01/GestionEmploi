package dao;

import model.EmploiDuTemps;
import java.util.List;
public interface EmploiDuTempsDAO {
    void add(EmploiDuTemps e);
    void update(EmploiDuTemps e);
    void delete(int id);
    EmploiDuTemps findById(int id);
    List<EmploiDuTemps> findAll();
    List<EmploiDuTemps> findByClasse(int classeId);
    List<EmploiDuTemps> findByProfesseur(int profId);
    List<EmploiDuTemps> findBySalle(int salleId);
}
