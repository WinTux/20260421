package com.pepe.microservicio_kafka_almacen.ddbb;
import com.pepe.microservicio_kafka_base.DTO.Orden;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrdenRepository extends JpaRepository<OrdenDDBB, String> {
}