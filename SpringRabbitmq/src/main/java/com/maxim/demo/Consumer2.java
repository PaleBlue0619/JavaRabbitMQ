package com.maxim.demo;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class Consumer2 {

    @RabbitListener(queues = "work.queue")
    public void receive(byte[] message) {
        System.out.println(" [2] Received: " + new String(message));
    }
}
