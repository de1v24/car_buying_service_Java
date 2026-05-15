package CarDealer.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.beans.BeanInfo;
import org.springframework.amqp.core.Queue;

@Configuration
public class RabbitConfig {
    public static final String ORDER_REPLY_QUEUE = "order.reply.queue";
    public static final String ORDER_EXCHANGE = "order.exchange";
    public static final String ROUTING_KEY_REPLY = "order.approved";

    @Bean
    public Queue orderReplyQueue() {
        return new Queue(ORDER_REPLY_QUEUE, true);
    }

    @Bean
    public DirectExchange orderExchange() {
        return new DirectExchange(ORDER_EXCHANGE);
    }

    @Bean
    public Binding replyBinding(Queue orderReplyQueue, DirectExchange orderExchange) {
        return BindingBuilder.bind(orderReplyQueue).to(orderExchange).with(ROUTING_KEY_REPLY);
    }
}
