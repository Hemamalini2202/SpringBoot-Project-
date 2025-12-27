package com.examly.springapp.service;

import com.examly.springapp.model.Product;
import com.examly.springapp.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepo productRepo;

    @Override
    public Product addProduct(Product product) {
        return productRepo.save(product);
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }

    @Override
    public Product getProductById(Long id) {
        Optional<Product> product = productRepo.findById(id);
        return product.orElse(null);
    }

    @Override
    public Product updateProduct(Long id, Product product) {
        Optional<Product> existingProduct = productRepo.findById(id);
        if(existingProduct.isPresent()) {
            Product p = existingProduct.get();
            p.setProductName(product.getProductName());
            p.setPrice(product.getPrice());
            p.setCategory(product.getCategory());
            return productRepo.save(p);
        }
        return null;
    }

    @Override
    public List<Product> getProductsByCategoryName(String categoryName) {
        return productRepo.findByCategoryCategoryName(categoryName);
    }

    @Override
    public List<Product> getProductsByName(String productName) {
        return productRepo.findByProductName(productName);
    }
}
