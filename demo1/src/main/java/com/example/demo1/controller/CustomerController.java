package com.example.demo1.controller;


import com.example.demo1.entity.Customer;
import com.example.demo1.service.CustomerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }


    @GetMapping
    public List<Customer> getAllCustomers() {
        return service.getAllCustomers();
    }

    @PostMapping
    public Customer saveCustomer(@RequestBody Customer customer) {
        return service.saveCustomer(customer);
    }

    @GetMapping("/{id}")
    public Customer getCustomerById(@PathVariable Long id) {
        return service.getCustomerById(id);
    }

    @GetMapping("/email/{email}")
    public Customer getCustomerByEmail(@PathVariable String email) {
        return service.getCustomerByEmail(email);
    }

    @GetMapping("/city/{city}")
    public List<Customer> getCustomerByCity(@PathVariable String city) {
        return service.getCustomerByCity(city);
    }

    @GetMapping("/age/{age}")
    public List<Customer> getCustomersAboveAge(@PathVariable int age) {
        return service.getCustomerByAge(age);
    }

    @PostMapping("/list")
    public List<Customer> saveCustomers(@RequestBody List<Customer> customers) {
        return service.saveCustomerList(customers);
    }

//    @PostMapping("/list")
//    public List<Customer> addCustomers(@RequestBody List<Customer> customers) {
//        return service.addCustomers(customers);
//    }
}
