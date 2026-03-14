package com.lecture.lecture.repository;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class ShopRepository {
    public List<String> products = new ArrayList<>(
            Arrays.asList("Milk","Bread","Kefir")
    );

    public List<String> getProducts() {
        return products;
    }
    public void addProduct(String product) {
        products.add(product);
    }
    public void deleteProduct(String product) {
        products.remove(product);
    }
}
