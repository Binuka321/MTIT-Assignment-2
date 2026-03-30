package com.example.Order.Service;

import lombok.*;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Order {

    private String id;
    private String userId;
    private List<String> productIds;
    private Double totalAmount;
    private String status;
}