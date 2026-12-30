package com.joao.productcrud.services;

import com.joao.productcrud.entities.Product;
import com.joao.productcrud.repositories.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DeleteByIdProductService {
    private final ProductRepository productRepository;

    public ResponseEntity<Void> delete(Long id) {

        Optional<Product> productOptional = this.productRepository.findById(id);

        if(productOptional.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Product product = productOptional.get();
        this.productRepository.delete(product);

        return ResponseEntity.ok().build();
    }
}

