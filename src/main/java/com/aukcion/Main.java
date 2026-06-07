package com.aukcion;

import com.aukcion.dao.*;
import com.aukcion.db.ConnectionManager;
import com.aukcion.model.*;
import com.aukcion.service.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        ArtistDao artistDao = new ArtistDao();
        ArtworkDao artworkDao = new ArtworkDao();
        LotService lotService = new LotService();
        ParticipantDao participantDao = new ParticipantDao();
        LogisticsDao logisticsDao = new LogisticsDao();
        ReportService reportService = new ReportService();
        AukcionService auctionService = new AukcionService();

        try {

            System.out.println("===== ARTIST CRUD =====");

            Artist artist = new Artist(
                    "Demo Artist",
                    "Italy",
                    LocalDate.of(1980, 1, 1),
                    "Test artist"
            );

            int artistId = artistDao.insert(artist);
            System.out.println("Artist id = " + artistId);

            artist.setDescription("UPDATED");
            System.out.println("UPDATE = " + artistDao.update(artist));

            System.out.println(artistDao.findById(artistId).orElseThrow());

            System.out.println("DELETE = " + artistDao.delete(artistId));

            System.out.println("\n===== ARTWORK CRUD =====");

            Artwork artwork = new Artwork(
                    "Demo Artwork",
                    "Картина",
                    "Oil",
                    "100x100",
                    new BigDecimal("50000"),
                    2
            );

            int artworkId = artworkDao.insert(artwork);
            System.out.println("Artwork id = " + artworkId);

            artwork.setInsuranceCost(new BigDecimal("777777"));
            System.out.println("UPDATE = " + artworkDao.update(artwork));

            System.out.println(artworkDao.findById(artworkId).orElseThrow());

            System.out.println("DELETE = " + artworkDao.delete(artworkId));

            System.out.println("\n===== LOT SERVICE =====");

            int lotId = lotService.createLot(
                    new BigDecimal("100000"),
                    1,
                    2
            );

            System.out.println("Lot created = " + lotId);

            lotService.raisePrice(
                    lotId,
                    new BigDecimal("150000"),
                    1
            );

            System.out.println(lotService.getLot(lotId));

            lotService.closeLot(lotId, 1);

            System.out.println(lotService.getLot(lotId));

            System.out.println("\n===== REPORT (JOIN) =====");
            reportService.printArtworksWithArtists();

            System.out.println("\n===== PARTICIPANT BATCH =====");
            long start = System.currentTimeMillis();
            System.out.println("Time = " + (System.currentTimeMillis() - start) + " ms");

            System.out.println("\n===== TRANSACTION =====");

            int betId = auctionService.placeBet(
                    1,
                    4,
                    new BigDecimal("600000")
            );

            System.out.println("Bet id = " + betId);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionManager.close();
        }
    }
}