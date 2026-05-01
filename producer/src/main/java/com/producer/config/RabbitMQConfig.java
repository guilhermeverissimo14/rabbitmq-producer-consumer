package com.producer.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitAdmin;
import org.springframework.amqp.support.converter.SimpleMessageConverter;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String EXCHANGE_NAME = "order.exchange";
    public static final String QUEUE_NAME = "order.queue";
    public static final String QUEUE_USER = "user.queue";
    public static final String QUEUE_LOG = "log.queue";
    public static final String ROUTING_KEY_ORDER_CREATED = "order.created";
    public static final String ROUTING_KEY_ORDER_UPDATED = "order.updated";
    public static final String ROUTING_KEY_USER_UPDATED = "user.updated";
    public static final String ROUTING_KEY_USER_CREATED = "user.created";
    //public static final String ROUTING_KEY_USER_CREATED = "user.created.ok"; com esse ok ele ia apenas para a fila de log e não para a fila de user, porque a binding da fila de user é "user.*" e o routing key "user.created.ok" não corresponde a esse padrão, já que tem um nível a mais. Com "user.created" ele corresponde ao padrão "user.*" e vai para a fila de user, além de também ir para a fila de log que tem o binding "#", que corresponde a qualquer routing key.
    public static final String ROUTING_KEY_USER_DELETED = "payment.created";

    public static final String BINDING_KEY_ORDER = "order.*";
    public static final String BINDING_KEY_USER = "user.*";
    public static final String BINDING_KEY_LOG = "#";

    @Bean
    public TopicExchange exchange() {
        //Definition a durable topic exchange that is not auto-deleted
        return new TopicExchange(EXCHANGE_NAME, true, false);
    }

    @Bean
    public Queue queue() {
        return new Queue(QUEUE_NAME, true);
    }

    @Bean
    public Queue queueUser() {
        return new Queue(QUEUE_USER, true);
    }

    @Bean
    public Queue queueLog() {
        return new Queue(QUEUE_LOG, true);
    }

    @Bean
    public Binding bindingOrder(Queue queue, TopicExchange exchange) {
        return BindingBuilder.bind(queue).to(exchange).with(BINDING_KEY_ORDER);
    }

    @Bean
    public Binding bindingUser(Queue queueUser, TopicExchange exchange) {
        return BindingBuilder.bind(queueUser).to(exchange).with(BINDING_KEY_USER);
    }

    @Bean
    public Binding bindingLog(Queue queueLog, TopicExchange exchange) {
        return BindingBuilder.bind(queueLog).to(exchange).with(BINDING_KEY_LOG);
    }


    @Bean
    public SimpleMessageConverter messageConverter() {
        return new SimpleMessageConverter();
    }


    //Fazer a conexão com o RabbitMQ e criar as filas e exchanges automaticamente
    @Bean
    public RabbitAdmin rabbitAdmin(ConnectionFactory connectionFactory) {
        RabbitAdmin admin = new RabbitAdmin(connectionFactory);
        admin.setAutoStartup(true);
        return admin;
    }

    //Inicializar o RabbitAdmin para criar as filas, exchanges e bindings no RabbitMQ
    @Bean
    public ApplicationRunner rabbitInit(RabbitAdmin admin){
        return args -> admin.initialize();
    }

}