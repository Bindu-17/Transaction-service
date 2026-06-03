package com.bindu.transactionservice.service;

import com.bindu.transactionservice.model.Transaction;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {
  private static final  String TOPOC = "transaction";
  private final KafkaTemplate<String, Transaction> kafkaTemplate;
        this.kafkaTemplate =  kafkaTemplate;

}
public  void sendTransaction(Transaction transaction){
    kafkaTemplate.send(TOPIC, transaction);
    System.out.println("Transaction snet: " + transaction);
}
}
