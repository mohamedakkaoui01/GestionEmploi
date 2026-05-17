package dao.impl;

import dao.CreneauDAO;
import model.Creneau;
import util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CreneauDAOImpl implements CreneauDAO {
    private Connection getConnection() throws SQLException {
        return DatabaseConnection.getInstance().getConnection();
    }
    @Override
    public List<Creneau> findAll() {
        List<Creneau> list = new ArrayList<>();
        String sql = "SELECT * FROM creneau ORDER BY heure_debut";
        try (Connection con = getConnection(); Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(map(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
    @Override
    public Creneau findById(int id) {
        String sql = "SELECT * FROM creneau WHERE id=?";
        try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id); ResultSet rs = ps.executeQuery();
            if (rs.next()) return map(rs);
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }
    private Creneau map(ResultSet rs) throws SQLException {
        return new Creneau(rs.getInt("id"), rs.getTime("heure_debut").toLocalTime(),
                rs.getTime("heure_fin").toLocalTime(), rs.getString("libelle"));
    }
}

