package dao;

import model.Salle;
import java.util.List;
public interface SalleDAO {
    void add(Salle s);
    void update(Salle s);
    void delete(int id);
    Salle findById(int id);
    List<Salle> findAll();
}