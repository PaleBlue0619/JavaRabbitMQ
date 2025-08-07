package com.maxim.demo;

import org.springframework.amqp.core.Message;
import org.springframework.amqp.core.MessageProperties;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
public class ProducerService {

    private final RabbitTemplate rabbitTemplate;

    public ProducerService(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendMessage(String message) {
        Message msg = new Message(message.getBytes(), new MessageProperties());
        rabbitTemplate.send("work.queue", msg);
        System.out.println(" [x] Sent '" + message + "'");
    }
}

@Component
class Runner implements CommandLineRunner {

    @Autowired
    private ProducerService producerService;

    @Override
    public void run(String... args){
        for (int i = 1; i <= 5; i++) {
            producerService.sendMessage("Task " + i);
        }
    }
}
