package com.sdj.ojbackendjudgeservice.rabbitmq;

import com.rabbitmq.client.Channel;
import com.sdj.ojbackendjudgeservice.judge.JudgeService;
import jakarta.annotation.Resource;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.support.AmqpHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;

/**
 * @author 沈德俊2022217204
 * 消费者
 */
@Component
@Slf4j
public class MyMessageConsumer {

    @Resource
    private JudgeService judgeService;

    //指定程序监听的消息队列和确认机制
    @SneakyThrows
    @RabbitListener(queues = {"code_queue"},ackMode = "MANUAL")
    public void receiveMessage(String message, Channel channel, @Header(AmqpHeaders.DELIVERY_TAG) long deliverTag){
        log.info("收到消息：{}",message);
        long questionSubmitId = Long.parseLong(message);
        try{
            judgeService.doJudge(questionSubmitId);
            channel.basicAck(deliverTag,false);
        }catch (Exception e){
            channel.basicNack(deliverTag,false,false);
        }
    }
}
