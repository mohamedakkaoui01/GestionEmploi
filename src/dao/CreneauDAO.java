package dao;

import model.Creneau;
import java.util.List;
public interface CreneauDAO {
    List<Creneau> findAll();
    Creneau findById(int id);
}
