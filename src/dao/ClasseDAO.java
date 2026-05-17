package dao;

import model.Classe;
import java.util.List;
public interface ClasseDAO {
    void add(Classe c);
    void update(Classe c);
    void delete(int id);
    Classe findById(int id);
    List<Classe> findAll();
}
