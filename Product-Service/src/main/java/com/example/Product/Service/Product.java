package com.example.Product.Service;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Product {

    private String id;
    private String name;
    private Double price;
    private String description;
}