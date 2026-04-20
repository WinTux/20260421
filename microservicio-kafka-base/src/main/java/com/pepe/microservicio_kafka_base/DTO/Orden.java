package com.pepe.microservicio_kafka_base.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Orden {
    private String OrdenId;
    private String nombre;
    private int cantidd;
    private double precio;
}
