package com.aukcion.service;

import com.aukcion.db.ConnectionManager;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ReportService {

    public void printArtworksWithArtists() throws Exception {
        String sql = """
                SELECT
                    a.id,
                    a.name AS artwork_name,
                    ar.name AS artist_name
                FROM aukcion.artwork a
                INNER JOIN aukcion.artist ar
                    ON a.artist_id = ar.id
                ORDER BY a.id
                """;

        try (Connection conn = ConnectionManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("=== Artwork + Artist ===");
            while (rs.next()) {
                System.out.printf("id=%d | %s | %s%n",
                        rs.getInt("id"),
                        rs.getString("artwork_name"),
                        rs.getString("artist_name"));
            }
        }
    }
}