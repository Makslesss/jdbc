package com.aukcion.dao;

import com.aukcion.db.ConnectionManager;
import com.aukcion.model.Lot;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class LotDao {

    public int insert(Lot lot) throws SQLException {

        String sql = """
                INSERT INTO aukcion.lot
                (start_price, current_price, status,
                 auction_id, artwork_id, winner_id)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps =
                     conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setBigDecimal(1, lot.getStartPrice());
            ps.setBigDecimal(2, lot.getCurrentPrice());
            ps.setString(3, lot.getStatus());
            ps.setInt(4, lot.getAuctionId());
            ps.setInt(5, lot.getArtworkId());

            if (lot.getWinnerId() != null) {
                ps.setInt(6, lot.getWinnerId());
            } else {
                ps.setNull(6, Types.INTEGER);
            }

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    lot.setId(id);
                    return id;
                }
            }

            throw new SQLException("Не удалось получить ID лота");
        }
    }

    public List<Lot> findAll() throws SQLException {

        String sql = "SELECT * FROM aukcion.lot ORDER BY id";

        List<Lot> result = new ArrayList<>();

        try (Connection conn = ConnectionManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                result.add(mapRow(rs));
            }
        }

        return result;
    }

    public Optional<Lot> findById(int id) throws SQLException {

        String sql = "SELECT * FROM aukcion.lot WHERE id = ?";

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

    public boolean update(Lot lot) throws SQLException {

        String sql = """
                UPDATE aukcion.lot
                SET start_price = ?,
                    current_price = ?,
                    status = ?,
                    auction_id = ?,
                    artwork_id = ?,
                    winner_id = ?
                WHERE id = ?
                """;

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setBigDecimal(1, lot.getStartPrice());
            ps.setBigDecimal(2, lot.getCurrentPrice());
            ps.setString(3, lot.getStatus());
            ps.setInt(4, lot.getAuctionId());
            ps.setInt(5, lot.getArtworkId());

            if (lot.getWinnerId() != null) {
                ps.setInt(6, lot.getWinnerId());
            } else {
                ps.setNull(6, Types.INTEGER);
            }

            ps.setInt(7, lot.getId());

            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws SQLException {

        String sql = "DELETE FROM aukcion.lot WHERE id = ?";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    public List<Lot> findActiveLots() throws SQLException {

        String sql = """
                SELECT * FROM aukcion.lot
                WHERE status = 'ACTIVE'
                ORDER BY current_price DESC
                """;

        List<Lot> result = new ArrayList<>();

        try (Connection conn = ConnectionManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                result.add(mapRow(rs));
            }
        }

        return result;
    }

    private Lot mapRow(ResultSet rs) throws SQLException {

        return new Lot(
                rs.getInt("id"),
                rs.getBigDecimal("start_price"),
                rs.getBigDecimal("current_price"),
                rs.getString("status"),
                rs.getInt("auction_id"),
                rs.getInt("artwork_id"),
                (Integer) rs.getObject("winner_id")
        );
    }
}