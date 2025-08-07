package com.maxim.demo;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeoutException;

public class producer {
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

        // 5.创建队列Queue
        String QUEUE_NAME = "test001"; // 队列名称
        /* 其他参数:
        durable: 是否持久化, 表示mq重启之后, 这个队列是否还存在
        exculsive：是否独占, 表示这个队列只能被一个消费者消费, 当消费者断开之后, 自动删除队列
        autodelete：是否自动删除, 表示mq服务器在30秒内没有消费者消费这个队列的消息, 自动删除队列
        Map<String, Object>：其他参数
         */
        // 如果队列不存在，则创建, 如果存在，则使用这个队列[不会删除!!!]
        channel.queueDeclare(QUEUE_NAME, false, false, false, null);

        // 6.发送消息
        /*
        basicPublish(String exchange, String routingKey, AMQP.BasicProperties props, byte[] body)
        exchange：指定交换机, 简单模式下交换机会使用默认的交换机""
        routingKey：指定路由，简单情况下路由与队列同名一样即可成功绑定
        basicProperties：配置信息
        body：发送的消息数据
        */
        String message = "hello world";
        Collection<String> messages = List.of("hello world1", "hello world2", "hello world3");
        channel.basicPublish("", QUEUE_NAME, null,
                message.getBytes());
        channel.basicPublish("", QUEUE_NAME, null,
                messages.toString().getBytes());
        System.out.println(" [x] Sent '" + message + "'");

        // 7.关闭通道和连接
//        channel.close();
//        connection.close();
    }
}
