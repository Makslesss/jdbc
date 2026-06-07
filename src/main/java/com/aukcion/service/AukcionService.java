package com.aukcion.service;

import com.aukcion.db.ConnectionManager;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDateTime;

public class AukcionService {

    public int placeBet(int participantId, int lotId, BigDecimal amount) throws SQLException {
        String lotSql = """
                SELECT current_price, status
                FROM aukcion.lot
                WHERE id = ?
                FOR UPDATE
                """;

        String insertBetSql = """
                INSERT INTO aukcion.participant_bet (total, time_bet, participant_id, lot_id)
                VALUES (?, ?, ?, ?)
                """;

        String updateLotSql = """
                UPDATE aukcion.lot
                SET current_price = ?
                WHERE id = ?
                """;

        try (Connection conn = ConnectionManager.getConnection()) {
            conn.setAutoCommit(false);

            try {
                BigDecimal currentPrice;
                String status;

                try (PreparedStatement ps = conn.prepareStatement(lotSql)) {
                    ps.setInt(1, lotId);

                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            throw new SQLException("Лот не найден");
                        }
                        currentPrice = rs.getBigDecimal("current_price");
                        status = rs.getString("status");
                    }
                }

                if (!"ACTIVE".equalsIgnoreCase(status)) {
                    throw new SQLException("Лот не активен");
                }

                if (amount.compareTo(currentPrice) <= 0) {
                    throw new SQLException("Ставка должна быть больше текущей цены");
                }

                int betId;
                try (PreparedStatement ps = conn.prepareStatement(insertBetSql, Statement.RETURN_GENERATED_KEYS)) {
                    ps.setBigDecimal(1, amount);
                    ps.setTimestamp(2, Timestamp.valueOf(LocalDateTime.now()));
                    ps.setInt(3, participantId);
                    ps.setInt(4, lotId);
                    ps.executeUpdate();

                    try (ResultSet keys = ps.getGeneratedKeys()) {
                        if (!keys.next()) {
                            throw new SQLException("Не удалось получить id ставки");
                        }
                        betId = keys.getInt(1);
                    }
                }

                try (PreparedStatement ps = conn.prepareStatement(updateLotSql)) {
                    ps.setBigDecimal(1, amount);
                    ps.setInt(2, lotId);
                    ps.executeUpdate();
                }

                conn.commit();
                return betId;
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }
}