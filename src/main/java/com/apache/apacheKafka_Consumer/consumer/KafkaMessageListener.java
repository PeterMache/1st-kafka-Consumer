package com.apache.apacheKafka_Consumer.consumer;

import com.apache.apacheKafka_Consumer.dto.Customer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaMessageListener {

    Logger log = LoggerFactory.getLogger(KafkaMessageListener.class);

    @KafkaListener(topics = "javatechie-demo1", groupId = "my-group1")
    public void consumeEvents(Customer customer) {
        log.info("consumer consume the events {} ", customer.toString());
    }

//    @KafkaListener(topics = "javatechie-demo", groupId = "my-group")
//    public void consume1(String message) {
//        log.info("consumer consume the message 11 {} ", message);
//    }
//
//    @KafkaListener(topics = "javatechie-demo", groupId = "my-group")
//    public void consume2(String message) {
//        log.info("consumer consume the message 22 {} ", message);
//    }
//
//    @KafkaListener(topics = "javatechie-demo", groupId = "my-group")
//    public void consume3(String message) {
//        log.info("consumer consume the message 33 {} ", message);
//    }
//
//    //one of the consumer will be on stand by
//    @KafkaListener(topics = "javatechie-demo", groupId = "my-group")
//    public void consume4(String message) {
//        log.info("consumer consume the message 44 {} ", message);
//    }


}
