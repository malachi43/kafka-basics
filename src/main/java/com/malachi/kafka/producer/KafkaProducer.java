package com.malachi.kafka.producer;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class KafkaProducer {

    private final KafkaTemplate<String, String > kafkaTemplate;

    public void publishMessage(String message){
        log.info(String.format("Publishing message::: %s to Topic:::%s", message, "malachi"));
        kafkaTemplate.send("malachi", message);
    }
}
