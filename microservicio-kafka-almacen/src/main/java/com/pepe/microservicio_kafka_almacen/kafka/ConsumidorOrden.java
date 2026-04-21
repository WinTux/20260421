package com.pepe.microservicio_kafka_almacen.kafka;

import com.pepe.microservicio_kafka_almacen.ddbb.OrdenDDBB;
import com.pepe.microservicio_kafka_almacen.ddbb.OrdenRepository;
import com.pepe.microservicio_kafka_base.DTO.OrdenEvento;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class ConsumidorOrden {
    private static final Logger logger = LoggerFactory.getLogger(ConsumidorOrden.class);
    @Autowired
    private OrdenRepository ordenRepository;
    @KafkaListener(topics = "${spring.kafka.topic.name}", groupId = "${spring.kafka.consumer.group-id}")
    public void consumir(OrdenEvento evento) {
        logger.info(String.format("OrdenEvento recibido en microservicio Almacen: %s", evento.toString()));
        // Guardando datos en la base de datos (resolver más adelante)
        // Mapear evento -> entidad
        OrdenDDBB orden = new OrdenDDBB(
                evento.getOrden().getOrdenId(),
                evento.getOrden().getNombre(),
                evento.getOrden().getCantidd(),
                evento.getOrden().getPrecio()
        );
        // Guardar en BD
        ordenRepository.save(orden);

        logger.info("Orden guardada en la base de datos con ID: {}", evento.getOrden().getOrdenId());
    }
}
