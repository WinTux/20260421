package com.pepe.microservicio_kafka_orden.Kafka;

import com.pepe.microservicio_kafka_base.DTO.OrdenEvento;
import org.apache.kafka.clients.admin.NewTopic;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

@Service
public class ProductorOrden {
    private static final Logger LOG = LoggerFactory.getLogger(ProductorOrden.class);
    private KafkaTemplate<String, OrdenEvento> kafkaTemplate;
    private NewTopic topic;

    public ProductorOrden(KafkaTemplate<String, OrdenEvento> kafkaTemplate, NewTopic topic) {
        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
    }
    public void enviarMensaje(OrdenEvento evento){
        LOG.info("Enviando Mensaje de orden : {}", evento);
        Message<OrdenEvento> mensaje = MessageBuilder
                .withPayload(evento)
                .setHeader(KafkaHeaders.TOPIC,topic.name())
                .build();
        LOG.info("El topic donde se publicará es: "+topic.name());
        kafkaTemplate.send(mensaje);
    }
}
