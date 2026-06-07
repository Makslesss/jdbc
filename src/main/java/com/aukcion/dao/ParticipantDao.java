package com.aukcion.dao;

import com.aukcion.db.ConnectionManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ParticipantDao {

    public int insert() throws SQLException {

        String sql = "INSERT INTO aukcion.participant DEFAULT VALUES";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }

            throw new SQLException("No id");
        }
    }

    public List<Integer> findAll() throws SQLException {

        String sql = "SELECT id FROM aukcion.participant";

        List<Integer> list = new ArrayList<>();

        try (Connection conn = ConnectionManager.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(rs.getInt("id"));
            }
        }

        return list;
    }

    public boolean delete(int id) throws SQLException {

        String sql = "DELETE FROM aukcion.participant WHERE id = ?";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}