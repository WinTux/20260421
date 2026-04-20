package com.pepe.microservicio_kafka_orden.Controller;

import com.pepe.microservicio_kafka_base.DTO.Orden;
import com.pepe.microservicio_kafka_base.DTO.OrdenEvento;
import com.pepe.microservicio_kafka_orden.Kafka.ProductorOrden;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/orden")
public class OrdenController {
    private static final Logger logger = LoggerFactory.getLogger(OrdenController.class);
    private ProductorOrden productorOrden;

    public OrdenController(ProductorOrden productorOrden) {
        this.productorOrden = productorOrden;
    }
    @PostMapping
    public String recibirOrden(@RequestBody Orden orden){
        orden.setOrdenId(UUID.randomUUID().toString());
        OrdenEvento ordenEvento = new OrdenEvento();
        ordenEvento.setMensaje("Estado de la orden está en pendiente");
        ordenEvento.setOrden(orden);
        ordenEvento.setEstado("PENDIENTE");
        productorOrden.enviarMensaje(ordenEvento);
        logger.info("Orden enviada supuestamente con exito (OrdenController): "+ordenEvento);
        return "Orden publicada.";
    }
}
