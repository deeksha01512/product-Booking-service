package com.equipment.rental_system.controller;

import com.equipment.rental_system.api.ProductsApi;
import com.equipment.rental_system.model.Product;
import com.equipment.rental_system.service.ProductService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController implements ProductsApi {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @Override
    public ResponseEntity<List<com.equipment.rental_system.entity.Product>> productsGet() {
        return ResponseEntity.ok(service.getAll());
    }
    @Override
    public ResponseEntity<Void> productsPost(Product product) {
       // service.add(product);
        return ResponseEntity.status(201).build();
    }

    @Override
    public ResponseEntity<Void> productsIdDelete(
            @PathVariable Integer id   // ✅ FIX: added @PathVariable
    ) {
        service.delete(id.longValue());
        return ResponseEntity.noContent().build();
    }

    @Override
    public ResponseEntity<Void> bookProductIdPost(
            @PathVariable Integer productId   // ✅ FIX: added @PathVariable
    ) {
        service.book(productId.longValue());
        return ResponseEntity.ok().build();
    }

    @Override
    public ResponseEntity<Void> returnProductIdPost(
            @PathVariable Integer productId   // ✅ FIX: added @PathVariable
    ) {
        service.returnProduct(productId.longValue());
        return ResponseEntity.ok().build();
    }
}