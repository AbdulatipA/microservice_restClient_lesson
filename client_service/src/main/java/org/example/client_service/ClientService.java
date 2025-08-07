package org.example.client_service;

import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientService {
    private final RestClient restClient;

   public ResponseEntity<ShipDTO> createShip(ShipDTO ship) {
     return ResponseEntity.ok(
                restClient
                        .post()
                        .uri("/ships")
                        .body(ship)
                        .retrieve()
                        .body(ShipDTO.class)
     );
   }


   public ResponseEntity<ShipDTO> getShip(Long id) {
       return ResponseEntity.ok(
               restClient
                       .get()
                       .uri("/ships/{id}", id)
                       .retrieve()
                       .body(ShipDTO.class)
       );
   }


    public ResponseEntity<List<ShipDTO>> getAllShips() {
        List<ShipDTO> ships = restClient
                .get()
                .uri("/ships")
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});

        return ResponseEntity.ok(ships);
    }


    public ResponseEntity<Void> deleteShip(Long id) {
       return restClient
                       .delete()
                       .uri("/ships/{id}", id)
                       .retrieve()
                       .toBodilessEntity();
    }
}
