package com.producer.controller;
import com.producer.dto.OrderDTO;
import com.producer.service.OrderProducerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/order")
public class OrderController {

    private final OrderProducerService orderProducerService;

    // Logger para registrar as atividades do controlador
    private static final Logger log = LoggerFactory.getLogger(OrderController.class);

    // Injeção de dependência do serviço de produção de pedidos
    public OrderController(OrderProducerService orderProducerService){
        this.orderProducerService = orderProducerService;
    }

    // Endpoint para criar um novo pedido
    @PostMapping
    public ResponseEntity<String> createOrder(@RequestBody OrderDTO order){
        log.info("Recebida requisição para criar pedido: {}", order);
        orderProducerService.publishOrder(order);
        return ResponseEntity.status(HttpStatus.CREATED).body("Pedido criado e publicado no RabbitMQ");

    }



}
