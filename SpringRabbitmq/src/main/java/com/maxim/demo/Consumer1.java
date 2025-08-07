package com.maxim.demo;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class Consumer1 {

    @RabbitListener(queues = "work.queue")
    public void receive(byte[] message) {
        System.out.println(" [1] Received: " + new String(message));
    }
}
