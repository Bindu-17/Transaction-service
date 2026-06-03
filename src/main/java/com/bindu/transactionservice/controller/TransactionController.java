package com.bindu.transactionservice.controller;

import com.bindu.transactionservice.model.Transaction;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.bindu.transactionservice.service.KafkaProducerService;
@RestController
@RequestMapping("/transactions")

public class TransactionController {
    private final KafkaProducerService producerService;
    public  TransactionController(kafkaProducerService producerService){
        this.producerSerivce = producerService;
    }
    @PostMapping
    public String sendTransaction(@RequestBody Transaction transaction) {
        producerService.sendTransaction(transaction);
        return "Transaction sent to Kafka";
    }
}


}
