package org.example.client_service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clients")
@RequiredArgsConstructor
public class ClientController {
    private final ClientService clientService;

    @PostMapping
    public ResponseEntity<ShipDTO> create(@RequestBody ShipDTO ship) {
       return clientService.createShip(ship);
    }

    @GetMapping
    public ResponseEntity<List<ShipDTO>> findAll() {
        return clientService.getAllShips();
    }

    @GetMapping("{id}")
    public ResponseEntity<ShipDTO> findById(@PathVariable Long id) {
        return clientService.getShip(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
         clientService.deleteShip(id);
         return ResponseEntity.ok("Судно удалено из базы данных");
    }
}
