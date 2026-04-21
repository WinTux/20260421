package com.pepe.microservicio_kafka_email.kafka;

import com.pepe.microservicio_kafka_base.DTO.OrdenEvento;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class ConsumidorOrden {
    private static final Logger logger = LoggerFactory.getLogger(ConsumidorOrden.class);
    @KafkaListener(topics = "${spring.kafka.topic.name}", groupId = "${spring.kafka.consumer.group-id}")
    public void consumir(OrdenEvento evento) {
        logger.info(String.format("OrdenEvento recibido en microservicio Email: %s", evento.toString()));
        // Guardando datos en la base de datos (resolver más adelante)
    }
}
