package dao.impl;

import dao.ProfesseurDAO;
import model.Professeur;
import util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProfesseurDAOImpl implements ProfesseurDAO {
    private Connection getConnection() throws SQLException {
        return DatabaseConnection.getInstance().getConnection();
    }
    @Override
    public void add(Professeur p) {
        String sql = "INSERT INTO professeur (nom, prenom, email, specialite) VALUES (?, ?, ?, ?)";
        try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, p.getNom()); ps.setString(2, p.getPrenom()); ps.setString(3, p.getEmail()); ps.setString(4, p.getSpecialite());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) p.setId(rs.getInt(1));
        } catch (SQLException e) { e.printStackTrace(); }
    }
    @Override
    public void update(Professeur p) {
        String sql = "UPDATE professeur SET nom=?, prenom=?, email=?, specialite=? WHERE id=?";
        try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getNom()); ps.setString(2, p.getPrenom()); ps.setString(3, p.getEmail()); ps.setString(4, p.getSpecialite()); ps.setInt(5, p.getId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
    @Override
    public void delete(int id) {
        String sql = "DELETE FROM professeur WHERE id=?";
        try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id); ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
    @Override
    public Professeur findById(int id) {
        String sql = "SELECT * FROM professeur WHERE id=?";
        try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id); ResultSet rs = ps.executeQuery();
            if (rs.next()) return map(rs);
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }
    @Override
    public List<Professeur> findAll() {
        List<Professeur> list = new ArrayList<>();
        String sql = "SELECT * FROM professeur ORDER BY nom";
        try (Connection con = getConnection(); Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(map(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
    private Professeur map(ResultSet rs) throws SQLException {
        return new Professeur(rs.getInt("id"), rs.getString("nom"), rs.getString("prenom"), rs.getString("email"), rs.getString("specialite"));
    }
}

