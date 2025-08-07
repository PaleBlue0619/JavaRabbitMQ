package com.maxim.demo;

import com.rabbitmq.client.*;

import java.io.IOException;
import java.util.concurrent.TimeoutException;

public class consumer {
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
        Channel channel = connection.createChannel();

        // (假设不用交换机)

        // 5.使用队列Queue
        String QUEUE_NAME = "test001"; // 队列名称
        /* 其他参数:
        durable: 是否持久化, 表示mq重启之后, 这个队列是否还存在
        exculsive：是否独占, 表示这个队列只能被一个消费者消费, 当消费者断开之后, 自动删除队列
        autodelete：是否自动删除, 表示mq服务器在30秒内没有消费者消费这个队列的消息, 自动删除队列
        Map<String, Object>：其他参数
         */
        // 如果队列不存在，则创建, 如果存在，则使用这个队列[不会删除!!!]
        channel.queueDeclare(QUEUE_NAME, false, false, false, null);

        // 6.接收消息
        /*
        autoAck: 是否自动确认（消费者在收到消息之后是否自动给rabbitmq发送回执）
        callback: 回调函数
        */
        channel.basicConsume(QUEUE_NAME, true,
                new MySelfConsumer(channel));
    }
}

class MySelfConsumer extends DefaultConsumer {
    public MySelfConsumer(Channel channel) {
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
        System.out.println("consumerTag:" + consumerTag);
        System.out.println("exchange:" + envelope.getExchange());
        System.out.println("routingKey:" + envelope.getRoutingKey());
        System.out.println("properties:" + properties);
        System.out.println("receive:" + new String(body)); // 字节数组 -> 字符串
    }
}