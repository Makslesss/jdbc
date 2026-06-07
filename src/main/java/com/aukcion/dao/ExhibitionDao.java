package com.aukcion.dao;

import com.aukcion.db.ConnectionManager;
import com.aukcion.model.Exhibition;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ExhibitionDao {

    public int insert(Exhibition e) throws SQLException {

        String sql = """
                INSERT INTO aukcion.exhibition
                (name, start_date, end_date, gallery_id)
                VALUES (?, ?, ?, ?)
                """;

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, e.getName());
            ps.setDate(2, Date.valueOf(e.getStartDate()));
            ps.setDate(3, Date.valueOf(e.getEndDate()));
            ps.setInt(4, e.getGalleryId());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }

            throw new SQLException("No id");
        }
    }

    public List<Exhibition> findAll() throws SQLException {

        String sql = "SELECT * FROM aukcion.exhibition";

        List<Exhibition> list = new ArrayList<>();

        try (Connection conn = ConnectionManager.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Exhibition(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDate("start_date").toLocalDate(),
                        rs.getDate("end_date").toLocalDate(),
                        rs.getInt("gallery_id")
                ));
            }
        }

        return list;
    }
}