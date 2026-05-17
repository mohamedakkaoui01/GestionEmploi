package dao.impl;


import dao.ClasseDAO;
import model.Classe;
import util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClasseDAOImpl implements ClasseDAO {
    private Connection getConnection() throws SQLException {
        return DatabaseConnection.getInstance().getConnection();
    }
    @Override
    public void add(Classe c) {
        String sql = "INSERT INTO classe (nom, niveau, filiere) VALUES (?, ?, ?)";
        try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, c.getNom()); ps.setString(2, c.getNiveau()); ps.setString(3, c.getFiliere());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) c.setId(rs.getInt(1));
        } catch (SQLException e) { e.printStackTrace(); }
    }
    @Override
    public void update(Classe c) {
        String sql = "UPDATE classe SET nom=?, niveau=?, filiere=? WHERE id=?";
        try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, c.getNom()); ps.setString(2, c.getNiveau()); ps.setString(3, c.getFiliere()); ps.setInt(4, c.getId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
    @Override
    public void delete(int id) {
        String sql = "DELETE FROM classe WHERE id=?";
        try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id); ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
    @Override
    public Classe findById(int id) {
        String sql = "SELECT * FROM classe WHERE id=?";
        try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id); ResultSet rs = ps.executeQuery();
            if (rs.next()) return map(rs);
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }
    @Override
    public List<Classe> findAll() {
        List<Classe> list = new ArrayList<>();
        String sql = "SELECT * FROM classe ORDER BY nom";
        try (Connection con = getConnection(); Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(map(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
    private Classe map(ResultSet rs) throws SQLException {
        return new Classe(rs.getInt("id"), rs.getString("nom"), rs.getString("niveau"), rs.getString("filiere"));
    }
}


