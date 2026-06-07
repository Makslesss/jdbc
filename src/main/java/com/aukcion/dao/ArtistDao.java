package com.aukcion.dao;

import com.aukcion.db.ConnectionManager;
import com.aukcion.model.Artist;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ArtistDao {

    public int insert(Artist artist) throws SQLException {
        String sql = """
                INSERT INTO aukcion.artist (name, country_birth, date_birth, description)
                VALUES (?, ?, ?, ?)
                """;

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, artist.getName());
            ps.setString(2, artist.getCountryBirth());
            if (artist.getDateBirth() != null) {
                ps.setObject(3, artist.getDateBirth());
            } else {
                ps.setObject(3, null);
            }
            ps.setString(4, artist.getDescription());

            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    int id = keys.getInt(1);
                    artist.setId(id);
                    return id;
                }
            }
            throw new SQLException("Не удалось получить id вставленного художника");
        }
    }

    public List<Artist> findAll() throws SQLException {
        String sql = """
                SELECT id, name, country_birth, date_birth, description
                FROM aukcion.artist
                ORDER BY id
                """;

        List<Artist> result = new ArrayList<>();

        try (Connection conn = ConnectionManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                result.add(mapRow(rs));
            }
        }

        return result;
    }

    public Optional<Artist> findById(int id) throws SQLException {
        String sql = """
                SELECT id, name, country_birth, date_birth, description
                FROM aukcion.artist
                WHERE id = ?
                """;

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(mapRow(rs)) : Optional.empty();
            }
        }
    }

    public boolean update(Artist artist) throws SQLException {
        String sql = """
                UPDATE aukcion.artist
                SET name = ?, country_birth = ?, date_birth = ?, description = ?
                WHERE id = ?
                """;

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, artist.getName());
            ps.setString(2, artist.getCountryBirth());
            if (artist.getDateBirth() != null) {
                ps.setObject(3, artist.getDateBirth());
            } else {
                ps.setObject(3, null);
            }
            ps.setString(4, artist.getDescription());
            ps.setInt(5, artist.getId());

            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM aukcion.artist WHERE id = ?";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    private Artist mapRow(ResultSet rs) throws SQLException {
        return new Artist(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("country_birth"),
                rs.getObject("date_birth", java.time.LocalDate.class),
                rs.getString("description")
        );
    }
}