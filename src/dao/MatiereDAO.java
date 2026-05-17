package dao;

import model.Matiere;
import java.util.List;
public interface MatiereDAO {
    void add(Matiere m);
    void update(Matiere m);
    void delete(int id);
    Matiere findById(int id);
    List<Matiere> findAll();
}
