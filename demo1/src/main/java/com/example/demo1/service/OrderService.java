package com.example.demo1.service;


import com.example.demo1.entity.Customer;
import com.example.demo1.entity.Orders;
import com.example.demo1.entity.Product;
import com.example.demo1.repository.CustomerRepository;
import com.example.demo1.repository.OrderRepository;
import com.example.demo1.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepo;

    @Autowired
    private CustomerRepository custRepo;

    @Autowired
    private ProductRepository productRepo;


    public Orders placeOrder(Long custId , Long ProdId , int qty){
        Customer customer=custRepo.findById(custId).orElse(null);

        if(customer!=null){
            Product product=productRepo.findById(ProdId).orElse(null);

            if(product!=null){
                Orders order = new Orders();
                order.setCustomer(customer);
                order.setProduct(product);
                order.setQuantityOrdered(qty);

                order.setTotalPrice(product.getPrice()*qty);

                return orderRepo.save(order);
            }
        }
        return null;
    }


    public List<Orders> getAllOrders(){
        return  orderRepo.findAll();
    }


}
