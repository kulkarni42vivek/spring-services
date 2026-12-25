package com.kulkarni42vivek.kafka_producer.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.kulkarni42vivek.kafka_producer.service.ProducerService;

import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/producer")
public class ProducerController {

	private final ProducerService producerService;

	public ProducerController(ProducerService producerService) {
			this.producerService = producerService;
		}

	@PostMapping("produce")
	@ResponseStatus(HttpStatus.CREATED)
	public void createProduct(@RequestBody String value) {
		this.producerService.updateLocation(value);
	}

}
