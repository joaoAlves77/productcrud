package com.joao.productcrud.services;

import com.joao.productcrud.dtos.ProductRequest;
import com.joao.productcrud.entities.Product;
import com.joao.productcrud.repositories.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UpdateByIdProductService {
    private final ProductRepository productRepository;

    public ResponseEntity<Void> update(Long id, ProductRequest productRequest) {

        Optional<Product> productOptional = this.productRepository.findById(id);

        if(productOptional.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Product product = productOptional.get();
        product.setName(productRequest.getName());
        product.setPrice(productRequest.getPrice());
        product.setQuantity(productRequest.getQuantity());

        this.productRepository.save(product);
        return ResponseEntity.ok().build();
    }
}
