package dao.impl;

import dao.EmploiDuTempsDAO;
import model.EmploiDuTemps;
import util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmploiDuTempsDAOImpl implements EmploiDuTempsDAO {
    private Connection getConnection() throws SQLException {
        return DatabaseConnection.getInstance().getConnection();
    }
    @Override
    public void add(EmploiDuTemps e) {
        String sql = "INSERT INTO emploi_du_temps (classe_id, matiere_id, professeur_id, salle_id, jour, creneau_id) VALUES (?,?,?,?,?,?)";
        try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, e.getClasseId()); ps.setInt(2, e.getMatiereId()); ps.setInt(3, e.getProfesseurId());
            ps.setInt(4, e.getSalleId()); ps.setString(5, e.getJour()); ps.setInt(6, e.getCreneauId());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) e.setId(rs.getInt(1));
        } catch (SQLException ex) { ex.printStackTrace(); }
    }
    @Override
    public void update(EmploiDuTemps e) {
        String sql = "UPDATE emploi_du_temps SET classe_id=?, matiere_id=?, professeur_id=?, salle_id=?, jour=?, creneau_id=? WHERE id=?";
        try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, e.getClasseId()); ps.setInt(2, e.getMatiereId()); ps.setInt(3, e.getProfesseurId());
            ps.setInt(4, e.getSalleId()); ps.setString(5, e.getJour()); ps.setInt(6, e.getCreneauId()); ps.setInt(7, e.getId());
            ps.executeUpdate();
        } catch (SQLException ex) { ex.printStackTrace(); }
    }
    @Override
    public void delete(int id) {
        String sql = "DELETE FROM emploi_du_temps WHERE id=?";
        try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id); ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
    @Override
    public EmploiDuTemps findById(int id) {
        String sql = baseSql() + " WHERE e.id=?";
        try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id); ResultSet rs = ps.executeQuery();
            if (rs.next()) return map(rs);
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }
    @Override
    public List<EmploiDuTemps> findAll() {
        List<EmploiDuTemps> list = new ArrayList<>();
        try (Connection con = getConnection(); Statement st = con.createStatement(); ResultSet rs = st.executeQuery(baseSql() + " ORDER BY FIELD(e.jour,'LUNDI','MARDI','MERCREDI','JEUDI','VENDREDI','SAMEDI'), c.heure_debut")) {
            while (rs.next()) list.add(map(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
    @Override
    public List<EmploiDuTemps> findByClasse(int classeId) {
        List<EmploiDuTemps> list = new ArrayList<>();
        String sql = baseSql() + " WHERE e.classe_id=? ORDER BY FIELD(e.jour,'LUNDI','MARDI','MERCREDI','JEUDI','VENDREDI','SAMEDI'), c.heure_debut";
        try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, classeId); ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(map(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
    @Override
    public List<EmploiDuTemps> findByProfesseur(int profId) {
        List<EmploiDuTemps> list = new ArrayList<>();
        String sql = baseSql() + " WHERE e.professeur_id=? ORDER BY FIELD(e.jour,'LUNDI','MARDI','MERCREDI','JEUDI','VENDREDI','SAMEDI'), c.heure_debut";
        try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, profId); ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(map(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
    @Override
    public List<EmploiDuTemps> findBySalle(int salleId) {
        List<EmploiDuTemps> list = new ArrayList<>();
        String sql = baseSql() + " WHERE e.salle_id=? ORDER BY FIELD(e.jour,'LUNDI','MARDI','MERCREDI','JEUDI','VENDREDI','SAMEDI'), c.heure_debut";
        try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, salleId); ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(map(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
    private String baseSql() {
        return "SELECT e.*, cl.nom as classe_nom, m.nom as matiere_nom, p.nom as prof_nom, s.numero as salle_numero, c.libelle as creneau_libelle " +
               "FROM emploi_du_temps e " +
               "JOIN classe cl ON e.classe_id = cl.id " +
               "JOIN matiere m ON e.matiere_id = m.id " +
               "JOIN professeur p ON e.professeur_id = p.id " +
               "JOIN salle s ON e.salle_id = s.id " +
               "JOIN creneau c ON e.creneau_id = c.id";
    }
    private EmploiDuTemps map(ResultSet rs) throws SQLException {
        EmploiDuTemps e = new EmploiDuTemps();
        e.setId(rs.getInt("id")); e.setClasseId(rs.getInt("classe_id")); e.setMatiereId(rs.getInt("matiere_id"));
        e.setProfesseurId(rs.getInt("professeur_id")); e.setSalleId(rs.getInt("salle_id"));
        e.setJour(rs.getString("jour")); e.setCreneauId(rs.getInt("creneau_id"));
        e.setClasseNom(rs.getString("classe_nom")); e.setMatiereNom(rs.getString("matiere_nom"));
        e.setProfesseurNom(rs.getString("prof_nom")); e.setSalleNumero(rs.getString("salle_numero"));
        e.setCreneauLibelle(rs.getString("creneau_libelle"));
        return e;
    }
}

