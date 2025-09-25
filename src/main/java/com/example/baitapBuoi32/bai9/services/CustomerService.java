package com.example.baitapBuoi32.bai9.services;

import com.example.baitapBuoi32.bai9.entity.Customer;
import com.example.baitapBuoi32.bai9.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    @Autowired
    private  CustomerRepository repository;



    public List<Customer> getAllCustomers() {
        return repository.findAll();
    }

    public Customer getCustomerById(int id) {
        return repository.findById(id).orElse(null);
    }

    public Customer addCustomer(Customer customer) {
        return repository.save(customer);
    }

    public Customer updateCustomer(int id, Customer customer) {
        customer.setId(id);
        return repository.save(customer);
    }

    public boolean deleteCustomer(int id) {
        return repository.deleteById(id);
    }
}