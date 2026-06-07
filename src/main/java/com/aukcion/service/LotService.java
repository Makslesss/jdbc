package com.aukcion.service;

import com.aukcion.dao.LotDao;
import com.aukcion.model.Lot;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class LotService {

    private final LotDao lotDao = new LotDao();

    // CREATE LOT
    public int createLot(BigDecimal startPrice,
                         int auctionId,
                         int artworkId) throws SQLException {

        Lot lot = new Lot(
                startPrice,
                startPrice,
                "ACTIVE",
                auctionId,
                artworkId,
                null
        );

        return lotDao.insert(lot);
    }

    // PLACE BET (бизнес-логика поверх DAO)
    public int raisePrice(int lotId,
                          BigDecimal newPrice,
                          int participantId) throws SQLException {

        Optional<Lot> optionalLot = lotDao.findById(lotId);

        if (optionalLot.isEmpty()) {
            throw new SQLException("Лот не найден");
        }

        Lot lot = optionalLot.get();

        if (!"ACTIVE".equalsIgnoreCase(lot.getStatus())) {
            throw new SQLException("Лот не активен");
        }

        if (newPrice.compareTo(lot.getCurrentPrice()) <= 0) {
            throw new SQLException("Ставка должна быть выше текущей цены");
        }

        lot.setCurrentPrice(newPrice);

        lotDao.update(lot);

        return lot.getId();
    }

    // CLOSE LOT (закрытие аукциона)
    public boolean closeLot(int lotId, int winnerId) throws SQLException {

        Optional<Lot> optionalLot = lotDao.findById(lotId);

        if (optionalLot.isEmpty()) {
            throw new SQLException("Лот не найден");
        }

        Lot lot = optionalLot.get();

        lot.setStatus("FINISHED");
        lot.setWinnerId(winnerId);

        return lotDao.update(lot);
    }

    // ACTIVE LOTS
    public List<Lot> getActiveLots() throws SQLException {
        return lotDao.findActiveLots();
    }

    // GET BY ID
    public Lot getLot(int id) throws SQLException {
        return lotDao.findById(id)
                .orElseThrow(() -> new SQLException("Лот не найден"));
    }
}