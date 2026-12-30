package com.joao.productcrud.services;

import com.joao.productcrud.entities.Product;
import com.joao.productcrud.repositories.ProductRepository;
import com.joao.productcrud.restcontrollers.ProductRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class CreateProductService {
    private final ProductRepository productRepository;

    public ResponseEntity<Long> create(ProductRequest productRequest) {

        Product product = new Product();

        product.setName(productRequest.getName());
        product.setPrice(productRequest.getPrice());
        product.setQuantity(productRequest.getQuantity());

        Product savedProduct = this.productRepository.save(product);

        return ResponseEntity.ok(savedProduct.getId());
    }
}
