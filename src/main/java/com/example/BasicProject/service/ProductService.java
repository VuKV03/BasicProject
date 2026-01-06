package com.example.BasicProject.service;

import com.example.BasicProject.entity.Product;
import com.example.BasicProject.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    public List<Product> findAll(){
        return productRepository.findAll();
    }

    public Product findById(Long id){
        return productRepository.findById(id).orElse(null);
    }

    public Product create(Product product){
        return productRepository.save(product);
    }

    public Product update(Long id, Product product){
        Product oldProduct = productRepository.findById(id).orElse(null);
        oldProduct.setName(product.getName());
        oldProduct.setPrice(product.getPrice());

        return productRepository.save(oldProduct);
    }

    public void deleteById(Long id){
        productRepository.deleteById(id);
    }
}
