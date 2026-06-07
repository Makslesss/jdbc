package com.aukcion.dao;

import com.aukcion.db.ConnectionManager;
import com.aukcion.model.Aukcion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AukcionDao {

    public int insert(Aukcion a) throws SQLException {

        String sql = "INSERT INTO aukcion.auction (gallery_id) VALUES (?)";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, a.getGalleryId());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    a.setId(id);
                    return id;
                }
            }

            throw new SQLException("No id");
        }
    }

    public List<Aukcion> findAll() throws SQLException {

        String sql = "SELECT * FROM aukcion.auction";

        List<Aukcion> list = new ArrayList<>();

        try (Connection conn = ConnectionManager.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Aukcion(
                        rs.getInt("id"),
                        rs.getInt("gallery_id")
                ));
            }
        }

        return list;
    }

    public Optional<Aukcion> findById(int id) throws SQLException {

        String sql = "SELECT * FROM aukcion.auction WHERE id = ?";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(new Aukcion(
                            rs.getInt("id"),
                            rs.getInt("gallery_id")
                    ));
                }
            }
        }

        return Optional.empty();
    }

    public boolean delete(int id) throws SQLException {

        String sql = "DELETE FROM aukcion.auction WHERE id = ?";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}