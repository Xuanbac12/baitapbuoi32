package com.example.baitapBuoi32.bai9.repository;

import com.example.baitapBuoi32.bai9.entity.Customer;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class CustomerRepository {

    private final Map<Integer, Customer> store = new HashMap<>();
    private int idCounter = 1;

    public List<Customer> findAll() {
        return new ArrayList<>(store.values());
    }

    public Optional<Customer> findById(int id) {
        return Optional.ofNullable(store.get(id));
    }

    public Customer save(Customer customer) {
        if (customer.getId() == 0) { // Thêm mới
            customer.setId(idCounter++);
        }
        store.put(customer.getId(), customer);
        return customer;
    }

    public boolean deleteById(int id) {
        return store.remove(id) != null;
    }
}