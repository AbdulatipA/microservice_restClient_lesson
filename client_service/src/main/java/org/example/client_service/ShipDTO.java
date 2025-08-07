package org.example.client_service;

import lombok.Data;

@Data
public class ShipDTO {
    private Long id;
    private String name;
    private String numberShip;
    private String nameOwnerShip;
}
