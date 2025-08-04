package com.ltclab.kafkalessons.consumer;

import com.ltclab.kafkalessons.payload.Message;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaConsumer {

    @KafkaListener(topics = "kafka-lessons", groupId = "groupId")
    void listener(Message message){
        System.out.println("Received message: " + message);
    }
}
