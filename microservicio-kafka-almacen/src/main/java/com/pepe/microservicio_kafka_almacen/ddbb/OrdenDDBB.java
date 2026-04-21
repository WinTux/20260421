package com.pepe.microservicio_kafka_almacen.ddbb;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name = "orden")
public class OrdenDDBB {
    @Id
    @Column(name = "id")
    private String OrdenId;
    private String nombre;
    @Column(name = "cantidad")
    private int cantidd;
    private double precio;

    public OrdenDDBB() {
    }

    public OrdenDDBB(String ordenId, String nombre, int cantidd, double precio) {
        OrdenId = ordenId;
        this.nombre = nombre;
        this.cantidd = cantidd;
        this.precio = precio;
    }

    public String getOrdenId() {
        return OrdenId;
    }

    public void setOrdenId(String ordenId) {
        OrdenId = ordenId;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCantidd() {
        return cantidd;
    }

    public void setCantidd(int cantidd) {
        this.cantidd = cantidd;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
}
