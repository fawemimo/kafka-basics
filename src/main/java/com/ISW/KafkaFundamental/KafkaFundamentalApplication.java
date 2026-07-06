package com.ISW.KafkaFundamental;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.core.KafkaTemplate;

@SpringBootApplication
public class KafkaFundamentalApplication {

	public static void main(String[] args) {
		SpringApplication.run(KafkaFundamentalApplication.class, args);
	}

	@Bean
	CommandLineRunner commandLineRunner(KafkaTemplate<String, String> kafkaTemplate){
		return args -> {
			for (int i = 0; i <= 100; i++) {
				kafkaTemplate.send("KafkaFundamental", "Hello world " + i);
			};
//			kafkaTemplate.send("KafkaFundamental", "hello world");
		};
	}
}
