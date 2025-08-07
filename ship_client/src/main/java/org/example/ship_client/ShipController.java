package org.example.ship_client;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ships")
@RequiredArgsConstructor
public class ShipController {
    private final ShipService shipService;
    private final String APIKEY = "standardKey";

    @PostMapping()
    public ResponseEntity<Ship> createShip(@RequestBody Ship ship, HttpServletRequest request) {
        validateKeyShip(request);
        return  ResponseEntity.ok(shipService.createShip(ship));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Ship> getShipById(@PathVariable long id, HttpServletRequest request) {
        validateKeyShip(request);
        return  ResponseEntity.ok(shipService.getShipById(id));
    }

    @GetMapping
    public ResponseEntity<List<Ship>> getAllShips(HttpServletRequest request) {
        validateKeyShip(request);
        return  ResponseEntity.ok(shipService.getAllShips());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable long id, HttpServletRequest request) {
        validateKeyShip(request);
        shipService.delete(id);
        return  ResponseEntity.ok("Лодка удалена");
    }

    private void validateKeyShip(HttpServletRequest request) {
       String key = request.getHeader("x-api-key");

       if (key == null || !key.equals(APIKEY)) {
            throw new RuntimeException("не найден x-api-key");
       }
    }
}
