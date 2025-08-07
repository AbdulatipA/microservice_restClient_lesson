package org.example.ship_client;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "ships")
@Data
public class Ship {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String numberShip;

    private String nameOwnerShip;

}
