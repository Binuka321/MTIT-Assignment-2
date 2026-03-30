package com.example.Inventory.Service;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Inventory {

    private String id;
    private String productId;
    private Integer quantity;
    private String location;
}