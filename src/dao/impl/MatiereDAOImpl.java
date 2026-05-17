package dao.impl;

import dao.MatiereDAO;
import model.Matiere;
import util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MatiereDAOImpl implements MatiereDAO {
    private Connection getConnection() throws SQLException {
        return DatabaseConnection.getInstance().getConnection();
    }
    @Override
    public void add(Matiere m) {
        String sql = "INSERT INTO matiere (code, nom) VALUES (?, ?)";
        try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, m.getCode()); ps.setString(2, m.getNom());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) m.setId(rs.getInt(1));
        } catch (SQLException e) { e.printStackTrace(); }
    }
    @Override
    public void update(Matiere m) {
        String sql = "UPDATE matiere SET code=?, nom=? WHERE id=?";
        try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, m.getCode()); ps.setString(2, m.getNom()); ps.setInt(3, m.getId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
    @Override
    public void delete(int id) {
        String sql = "DELETE FROM matiere WHERE id=?";
        try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id); ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
    @Override
    public Matiere findById(int id) {
        String sql = "SELECT * FROM matiere WHERE id=?";
        try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id); ResultSet rs = ps.executeQuery();
            if (rs.next()) return map(rs);
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }
    @Override
    public List<Matiere> findAll() {
        List<Matiere> list = new ArrayList<>();
        String sql = "SELECT * FROM matiere ORDER BY code";
        try (Connection con = getConnection(); Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(map(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
    private Matiere map(ResultSet rs) throws SQLException {
        return new Matiere(rs.getInt("id"), rs.getString("code"), rs.getString("nom"));
    }
}

