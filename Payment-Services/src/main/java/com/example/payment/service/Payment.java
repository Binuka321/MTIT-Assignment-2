package com.example.payment.service;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Payment {

    private String id;
    private String orderId;
    private Double amount;
    private String status;
}