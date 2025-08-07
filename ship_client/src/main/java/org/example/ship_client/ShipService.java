package org.example.ship_client;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ShipService {
    private final ShipRepo shipRepo;

    public Ship createShip(Ship ship) {
        return shipRepo.save(ship);
    }

    public Ship getShipById(long id) {

       return shipRepo.findById(id).orElseThrow(() -> new RuntimeException("not found"));
    }

    public List<Ship> getAllShips() {
        return shipRepo.findAll();
    }

    public void delete(long id) {
        shipRepo.deleteById(id);
    }
}
