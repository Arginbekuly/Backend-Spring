package com.lecture.lecture.controller;

import com.lecture.lecture.dto.ProductRequest;
import com.lecture.lecture.service.ShopProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
public class ShopController {
    @Autowired
    private ShopProductService shopProductService;

    @GetMapping("/shop/products/get")
    public List<String> getShopProducts() {
        return List.of("Milk", "Kefir");
    }

    @GetMapping("/shop/products/services")
    public List<String> getShopProductServices() {
        return shopProductService.getProducts();
    }

    @PostMapping("/shop/products/add")
    public void addProducts(@RequestBody ProductRequest request) {
        shopProductService.addProduct(request.getProduct());
    }

    @DeleteMapping("/shop/products/delete")
    public void deleteProducts(@RequestBody ProductRequest request) {
        shopProductService.deleteProduct(request.getProduct());
    }
}




