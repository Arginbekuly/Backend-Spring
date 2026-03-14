package com.lecture.lecture.service;

import com.lecture.lecture.repository.ShopRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ShopProductService {

    @Autowired
    ShopRepository shopRepository;

    public List<String> getProducts() {
        return shopRepository.getProducts();
    }
    public void addProduct(String productName) {
        shopRepository.addProduct(productName);
    }
    public void deleteProduct(String productName) {
        shopRepository.deleteProduct(productName);
    }
}
