package com.aukcion.dao;

import com.aukcion.db.ConnectionManager;
import com.aukcion.model.Logistics;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class LogisticsDao {

    public int insert(Logistics l) throws SQLException {

        String sql = """
                INSERT INTO aukcion.logistics
                (sender, receiver, sending_date, got_date, status, artwork_id)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps =
                     conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, l.getSender());
            ps.setString(2, l.getReceiver());
            ps.setDate(3, Date.valueOf(l.getSendingDate()));
            ps.setDate(4, l.getGotDate() == null ? null : Date.valueOf(l.getGotDate()));
            ps.setString(5, l.getStatus());
            ps.setInt(6, l.getArtworkId());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    l.setId(id);
                    return id;
                }
            }

            throw new SQLException("Не удалось получить ID logistics");
        }
    }

    public List<Logistics> findAll() throws SQLException {

        String sql = "SELECT * FROM aukcion.logistics ORDER BY id";

        List<Logistics> list = new ArrayList<>();

        try (Connection conn = ConnectionManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }

        return list;
    }

    public Optional<Logistics> findById(int id) throws SQLException {

        String sql = "SELECT * FROM aukcion.logistics WHERE id = ?";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next()
                        ? Optional.of(mapRow(rs))
                        : Optional.empty();
            }
        }
    }

    public boolean update(Logistics l) throws SQLException {

        String sql = """
                UPDATE aukcion.logistics
                SET sender = ?,
                    receiver = ?,
                    sending_date = ?,
                    got_date = ?,
                    status = ?,
                    artwork_id = ?
                WHERE id = ?
                """;

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, l.getSender());
            ps.setString(2, l.getReceiver());
            ps.setDate(3, Date.valueOf(l.getSendingDate()));
            ps.setDate(4, l.getGotDate() == null ? null : Date.valueOf(l.getGotDate()));
            ps.setString(5, l.getStatus());
            ps.setInt(6, l.getArtworkId());
            ps.setInt(7, l.getId());

            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws SQLException {

        String sql = "DELETE FROM aukcion.logistics WHERE id = ?";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    private Logistics mapRow(ResultSet rs) throws SQLException {

        return new Logistics(
                rs.getInt("id"),
                rs.getString("sender"),
                rs.getString("receiver"),
                rs.getDate("sending_date").toLocalDate(),
                rs.getDate("got_date") != null ? rs.getDate("got_date").toLocalDate() : null,
                rs.getString("status"),
                rs.getInt("artwork_id")
        );
    }
}