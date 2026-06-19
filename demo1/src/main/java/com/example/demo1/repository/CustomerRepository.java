package com.example.demo1.repository;

import com.example.demo1.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    Optional<Customer> findByEmail(String email);

    List<Customer> findByCity(String city);

    List<Customer> findByAgeGreaterThan(int age);
}
