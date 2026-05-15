package CarDealer.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {
    public static final String STORAGE_QUEUE = "storage.order.queue";
    public static final String ORDER_EXCHANGE = "order.exchange";
    public static final String ROUTING_KEY = "order.created";

    @Bean
    public DirectExchange orderExchange() {
        return new DirectExchange(ORDER_EXCHANGE);
    }

    @Bean
    public Queue storageQueue() {
        return new Queue(STORAGE_QUEUE, true);
    }

    @Bean
    public Binding binding(Queue storageQueue, DirectExchange orderExchange) {
        return BindingBuilder.bind(storageQueue).to(orderExchange).with(ROUTING_KEY);
    }
}
