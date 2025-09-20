package com.malachi.kafka.consumer;

import com.malachi.kafka.payload.Student;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class KafkaConsumer {

//    @KafkaListener(topics = "malachi", groupId = "myGroup")
      public void subscribeToTopic(String message){
        log.info(String.format("Consuming message from malachi topic:::", message));
    }

    @KafkaListener(topics = "uko", groupId = "myGroup")
    public void subscribeToTopic(Student student){
        log.info(String.format("Consuming message from malachi topic:::%s", student));
    }

}
