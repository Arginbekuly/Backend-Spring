package com.lecture.lecture.controller;

import com.lecture.lecture.service.ShopProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController

public class OrderController {
    @Autowired
    ShopProductService ShopProductService;

    @GetMapping
    public List<String> getShopProducts() {
        return ShopProductService.getProducts();
    }
}

