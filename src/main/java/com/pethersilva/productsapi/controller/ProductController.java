package com.pethersilva.productsapi.controller;

import com.pethersilva.productsapi.model.Product;
import com.pethersilva.productsapi.repository.ProductRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("products")
public class ProductController {

    private ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @PostMapping
    public Product save(@RequestBody Product product) {
        product.setId(UUID.randomUUID().toString());
        productRepository.save(product);
        System.out.println("Product saved: " + product);
        return product;
    }

    @GetMapping("/{id}")
    public Product getProductByID(@PathVariable("id") String id) {
         return  productRepository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void deleteProductByID(@PathVariable("id") String id) {
        productRepository.deleteById(id);
    }

    @PutMapping("/{id}")
    public void updateProduct(@PathVariable("id") String id,
                              @RequestBody Product product) {
        product.setId(id);
        productRepository.save(product);
    }

    @GetMapping
    public List<Product> getProductByName(@RequestParam("name") String name) {
        return productRepository.findByName(name);
    }
}