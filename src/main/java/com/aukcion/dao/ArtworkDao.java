package com.aukcion.dao;

import com.aukcion.db.ConnectionManager;
import com.aukcion.model.Artwork;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ArtworkDao {

    public int insert(Artwork artwork) throws SQLException {

        String sql = """
                INSERT INTO aukcion.artwork
                (name, artwork_type, technic,
                 size_artwork, insurance_cost, artist_id)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps =
                     conn.prepareStatement(
                             sql,
                             Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, artwork.getName());
            ps.setString(2, artwork.getArtworkType());
            ps.setString(3, artwork.getTechnic());
            ps.setString(4, artwork.getSizeArtwork());
            ps.setBigDecimal(5, artwork.getInsuranceCost());
            ps.setInt(6, artwork.getArtistId());

            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {

                if (keys.next()) {

                    int id = keys.getInt(1);
                    artwork.setId(id);

                    return id;
                }
            }

            throw new SQLException(
                    "Не удалось получить id картины");
        }
    }
    public List<Artwork> findAll() throws SQLException {

        String sql = """
            SELECT id,
                   name,
                   artwork_type,
                   technic,
                   size_artwork,
                   insurance_cost,
                   artist_id
            FROM aukcion.artwork
            ORDER BY id
            """;

        List<Artwork> artworks = new ArrayList<>();

        try (Connection conn = ConnectionManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                artworks.add(mapRow(rs));
            }
        }

        return artworks;
    }
    public Optional<Artwork> findById(int id) throws SQLException {

        String sql = """
            SELECT id,
                   name,
                   artwork_type,
                   technic,
                   size_artwork,
                   insurance_cost,
                   artist_id
            FROM aukcion.artwork
            WHERE id = ?
            """;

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
    public boolean update(Artwork artwork) throws SQLException {

        String sql = """
            UPDATE aukcion.artwork
            SET name = ?,
                artwork_type = ?,
                technic = ?,
                size_artwork = ?,
                insurance_cost = ?,
                artist_id = ?
            WHERE id = ?
            """;

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, artwork.getName());
            ps.setString(2, artwork.getArtworkType());
            ps.setString(3, artwork.getTechnic());
            ps.setString(4, artwork.getSizeArtwork());
            ps.setBigDecimal(5, artwork.getInsuranceCost());
            ps.setInt(6, artwork.getArtistId());
            ps.setInt(7, artwork.getId());

            return ps.executeUpdate() > 0;
        }
    }
    public boolean delete(int id) throws SQLException {

        String sql =
                "DELETE FROM aukcion.artwork WHERE id = ?";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }
    private Artwork mapRow(ResultSet rs)
            throws SQLException {

        return new Artwork(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("artwork_type"),
                rs.getString("technic"),
                rs.getString("size_artwork"),
                rs.getBigDecimal("insurance_cost"),
                rs.getInt("artist_id")
        );
    }
}