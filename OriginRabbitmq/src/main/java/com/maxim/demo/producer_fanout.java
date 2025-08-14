package com.maxim.demo;

import com.rabbitmq.client.BuiltinExchangeType;
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;

import java.io.IOException;
import java.util.concurrent.TimeoutException;

public class producer_fanout {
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

        // 5.创建交换机
        /*
        exchange: 交换机名称
        type: 交换机类型:
            -"direct":定向
            -"fanout":广播, 发送消息到所有绑定的队列
            -"topic": 通配符的方式
            -"headers": 参数匹配(用的很少)
         durable: 是否持久化
         autoDelete: 是否自动删除
         internal: 是否内部使用
         */
        String exchangeName = "test_fanout"; // 广播类型交换机
        channel.exchangeDeclare(exchangeName,
                BuiltinExchangeType.FANOUT,
                true,
                false,
                false,
                null);

        // 6.创建队列
        String queueName1 = "test_001";
        String queueName2 = "test_002"; // 声明两个队列
        channel.queueDeclare(queueName1, true, false, false, null);
        channel.queueDeclare(queueName2, true, false, false, null);

        // 7.绑定队列和交换机
        /*
        queue: 队列名称
        exchange: 交换机名称
        routingKey: 路由键，绑定规则, 如果交换机的类型为fanout, routingKey设置为""
         */
        channel.queueBind(queueName1, exchangeName, "");
        channel.queueBind(queueName2, exchangeName, "");

        // 8.发送消息
        String message = "hello world";
        channel.basicPublish(exchangeName, "", null, message.getBytes());

        // 9.释放资源
    }
}
