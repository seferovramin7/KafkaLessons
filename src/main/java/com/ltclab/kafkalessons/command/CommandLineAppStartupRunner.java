package com.ltclab.kafkalessons.command;

import com.ltclab.kafkalessons.payload.Message;
import com.ltclab.kafkalessons.producer.KafkaProducer;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class CommandLineAppStartupRunner implements CommandLineRunner {

    private final KafkaProducer kafkaProducer;

    public CommandLineAppStartupRunner(KafkaProducer kafkaProducer) {
        this.kafkaProducer = kafkaProducer;
    }

    @Override
    public void run(String... args) throws Exception {
        kafkaProducer.sendMessage(new Message("Ramin", "Hello from command line runner"));
    }
}
