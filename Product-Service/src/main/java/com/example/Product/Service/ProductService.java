package com.example.Product.Service;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ProductService {

    private final List<Product> products = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public List<Product> getAllProducts() {
        return new ArrayList<>(products);
    }

    public Product saveProduct(Product product) {
        if (product.getId() == null) {
            product.setId(String.valueOf(idGenerator.getAndIncrement()));
        }
        products.add(product);
        return product;
    }
}