package com.kulkarni42vivek.kafka_producer.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class ConsumerService {

	@KafkaListener(topics = "test-kafka-one" , groupId = "test-group")
	public void consumeMessage(String value) {
		System.out.println(" -->> consuming records - " + value);
	}
}
