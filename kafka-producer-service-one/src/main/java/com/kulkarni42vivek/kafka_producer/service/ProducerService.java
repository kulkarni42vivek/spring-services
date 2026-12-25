package com.kulkarni42vivek.kafka_producer.service;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class ProducerService {
	
	private final KafkaTemplate<String, String> kt;
	
	ProducerService(KafkaTemplate<String, String> kt){
		this.kt = kt;
	}
	
	public void updateLocation(String location) {
		for(int i = 0;i<20;i++) {
			kt.send("test-kafka-one",location+i);
			System.out.println("Kafka msg sent " + location);
		}
	}
}
