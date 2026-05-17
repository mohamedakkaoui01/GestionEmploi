package dao.impl;


import dao.UtilisateurDAO;
import model.Utilisateur;
import util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UtilisateurDAOImpl implements UtilisateurDAO {
    private Connection getConnection() throws SQLException {
        return DatabaseConnection.getInstance().getConnection();
    }
    @Override
    public void add(Utilisateur u) {
        String sql = "INSERT INTO utilisateur (username, password, role, professeur_id, classe_id, nom_affichage) VALUES (?,?,?,?,?,?)";
        try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, u.getUsername()); ps.setString(2, u.getPassword()); ps.setString(3, u.getRole());
            if (u.getProfesseurId() != null) ps.setInt(4, u.getProfesseurId()); else ps.setNull(4, Types.INTEGER);
            if (u.getClasseId() != null) ps.setInt(5, u.getClasseId()); else ps.setNull(5, Types.INTEGER);
            ps.setString(6, u.getNomAffichage());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) u.setId(rs.getInt(1));
        } catch (SQLException e) { e.printStackTrace(); }
    }
    @Override
    public void update(Utilisateur u) {
        String sql = "UPDATE utilisateur SET username=?, password=?, role=?, professeur_id=?, classe_id=?, nom_affichage=? WHERE id=?";
        try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, u.getUsername()); ps.setString(2, u.getPassword()); ps.setString(3, u.getRole());
            if (u.getProfesseurId() != null) ps.setInt(4, u.getProfesseurId()); else ps.setNull(4, Types.INTEGER);
            if (u.getClasseId() != null) ps.setInt(5, u.getClasseId()); else ps.setNull(5, Types.INTEGER);
            ps.setString(6, u.getNomAffichage()); ps.setInt(7, u.getId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
    @Override
    public void delete(int id) {
        String sql = "DELETE FROM utilisateur WHERE id=?";
        try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id); ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
    @Override
    public Utilisateur findById(int id) {
        String sql = "SELECT * FROM utilisateur WHERE id=?";
        try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id); ResultSet rs = ps.executeQuery();
            if (rs.next()) return map(rs);
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }
    @Override
    public Utilisateur findByUsername(String username) {
        String sql = "SELECT * FROM utilisateur WHERE username=?";
        try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username); ResultSet rs = ps.executeQuery();
            if (rs.next()) return map(rs);
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }
    @Override
    public List<Utilisateur> findAll() {
        List<Utilisateur> list = new ArrayList<>();
        String sql = "SELECT * FROM utilisateur ORDER BY username";
        try (Connection con = getConnection(); Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(map(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
    private Utilisateur map(ResultSet rs) throws SQLException {
        Utilisateur u = new Utilisateur();
        u.setId(rs.getInt("id")); u.setUsername(rs.getString("username")); u.setPassword(rs.getString("password"));
        u.setRole(rs.getString("role")); u.setNomAffichage(rs.getString("nom_affichage"));
        int profId = rs.getInt("professeur_id");
        if (!rs.wasNull()) u.setProfesseurId(profId);
        int classeId = rs.getInt("classe_id");
        if (!rs.wasNull()) u.setClasseId(classeId);
        return u;
    }
}
