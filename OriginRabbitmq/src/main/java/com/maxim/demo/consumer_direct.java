package com.maxim.demo;

import com.rabbitmq.client.*;

import java.io.IOException;
import java.util.concurrent.TimeoutException;

public class consumer_direct {
    private static final String HOST = "localhost";
    private static final String VirtualHOST = "/";
    private static final String USERNAME = "guest";
    private static final String PASSWORD = "guest";
    public static void main(String[] args) throws IOException, TimeoutException {
        // 1.创建连接工厂
        ConnectionFactory connFactory = new ConnectionFactory();

        // 2.设置参数
        connFactory.setHost(HOST); // 默认值为主机
        connFactory.setVirtualHost(VirtualHOST);
        connFactory.setUsername(USERNAME);
        connFactory.setPassword(PASSWORD);

        // 3.创建连接Connection
        Connection connection = connFactory.newConnection();

        // 4.创建Channel
        Channel channel1 = connection.createChannel();
        Channel channel2 = connection.createChannel();

        // 5.绑定队列
        String queueName1 = "test_direct_001";
        String queueName2 = "test_direct_002";

        // 6.接收消息
        /*
        autoAck: 是否自动确认（消费者在收到消息之后是否自动给rabbitmq发送回执）
        callback: 回调函数
        */
        channel1.basicConsume(queueName1, true,
                new MySelfConsumer_direct(channel1));
        channel2.basicConsume(queueName2, true,
                new MySelfConsumer_direct(channel2));

    }
}

class MySelfConsumer_direct extends DefaultConsumer {
    public MySelfConsumer_direct(Channel channel) {
        super(channel);
    }
    // 回调方法, 当收到消息后, 会自动执行该方法
    /*
    consumerTag 消费者标签，在channel.basicConsume时候可以指定或由服务器生成
    envelope 交换机信息，路由信息...
    properties 配置属性
    body 消息数据
     */

    @Override
    public void handleDelivery(String consumerTag, Envelope envelope, AMQP.BasicProperties properties, byte[] body) throws IOException {
        System.out.println("channel:" + getChannel());
        System.out.println("consumerTag:" + consumerTag);
        System.out.println("exchange:" + envelope.getExchange());
        System.out.println("routingKey:" + envelope.getRoutingKey());
        System.out.println("properties:" + properties);
        System.out.println("receive:" + new String(body)); // 字节数组 -> 字符串
    }
}