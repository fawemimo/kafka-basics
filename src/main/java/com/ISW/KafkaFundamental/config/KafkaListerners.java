package com.ISW.KafkaFundamental.config;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaListerners {

    @KafkaListener(
            topics="kafkaFundamental",
            groupId="groupid"
    )
    void listener(String data){
        System.out.println("Listerner received: " + data);
    }
}
