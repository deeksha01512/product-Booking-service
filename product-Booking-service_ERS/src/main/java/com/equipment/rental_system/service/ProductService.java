package com.equipment.rental_system.service;

import com.equipment.rental_system.entity.Product;
import com.equipment.rental_system.repository.ProductRepository;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public List<Product> getAll() {
        return repo.findAll();
    }

    public Product add(Product p) {
        p.setAvailable(true);
        return repo.save(p);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public void book(Long id) {
        Product p = repo.findById(id).orElseThrow();
        p.setAvailable(false);
        repo.save(p);
    }

    public void returnProduct(Long id) {
        Product p = repo.findById(id).orElseThrow();
        p.setAvailable(true);
        repo.save(p);
    }
}