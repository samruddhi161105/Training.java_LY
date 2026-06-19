package com.example.demo1.controller;

import com.example.demo1.entity.Orders;
import com.example.demo1.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {
    @Autowired
    OrderService service;

    @PostMapping("/{customerId}/{productId}/{qty}")
    public Orders placeOrder(@PathVariable Long customerId , @PathVariable Long productId , @PathVariable int qty){

        return service.placeOrder(customerId,productId,qty);
    }


    @GetMapping
    List<Orders> getAllOrders(){
        return service.getAllOrders();
    }
}
