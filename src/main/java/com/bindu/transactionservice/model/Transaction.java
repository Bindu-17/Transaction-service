package com.bindu.transactionservice.model;

import lombok.Data;

@Data
public class Transaction {
    private  String transactionId;
    private String userId;
    private double amount;
    private String locatiopn;
    private  long timestamp;
}
