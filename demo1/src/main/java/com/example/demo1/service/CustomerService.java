package com.example.demo1.service;

import com.example.demo1.entity.Customer;
import com.example.demo1.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository repository;

    public CustomerService(CustomerRepository repository) {
        this.repository = repository;
    }

    public List<Customer> getAllCustomers() {
        return repository.findAll();
    }

    public Customer saveCustomer(Customer customer) {
        return repository.save(customer);
    }

    public Customer getCustomerById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Customer getCustomerByEmail(String email) {
        return repository.findByEmail(email).orElse(null);
    }

    public List<Customer> getCustomerByCity(String city) {
        return repository.findByCity(city);
    }

    public List<Customer> getCustomerByAge(int age) {
        return repository.findByAgeGreaterThan(age);
    }

    public List<Customer> saveCustomerList(List<Customer> customers) {
        return repository.saveAll(customers);
    }

    public List<Customer> addCustomers(List<Customer> customers) {
        return repository.saveAll(customers);
    }

}
