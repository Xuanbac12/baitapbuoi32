package com.example.baitapBuoi32.bai4.services;

import com.example.baitapBuoi32.bai4.entity.Product;
import org.springframework.stereotype.Service;

import java.util.*;
@Service
public class ProductService {

    private final Map<Integer, Product> store = new HashMap<>();
    private int idCounter = 1;

    public List<Product> getAllProducts(){
        Collection<Product> productsView = store.values();
        System.out.println("Collection: " +productsView);
        List<Product> products = new ArrayList<>(productsView);

        return products;
    }

    public Product add(Product product){
        product.setId(idCounter++);
        store.put(product.getId(), product);
        return product;
    }

    public Product getProductById(int id) {
        return store.getOrDefault(id, null);
    }

    public Product updateProduct(int id, Product product) {
        if (store.containsKey(id)) {
            product.setId(id);
            store.put(id, product);
            return product;
        }
        return null;
    }

    public boolean deleteProduct(int id) {
        return store.remove(id) != null;
    }

}
