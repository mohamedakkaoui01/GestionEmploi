package dao;

import model.Professeur;
import java.util.List;
public interface ProfesseurDAO {
    void add(Professeur p);
    void update(Professeur p);
    void delete(int id);
    Professeur findById(int id);
    List<Professeur> findAll();
}
