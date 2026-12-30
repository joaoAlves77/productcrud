package com.joao.productcrud.services;

import com.joao.productcrud.dtos.ProductResponse;
import com.joao.productcrud.repositories.ProductRepository;
import org.springframework.http.ResponseEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetByIdProductService {
    private final ProductRepository productRepository;

    public ResponseEntity<ProductResponse> getById(Long id) {

        ProductResponse productResponse = this.productRepository.findById(id)
                .map(product -> {
                    ProductResponse pr = new ProductResponse();

                    pr.setId(product.getId());
                    pr.setName(product.getName());
                    pr.setPrice(product.getPrice());
                    pr.setQuantity(product.getQuantity());

                    return pr;
                }).orElse(null);

        if (productResponse == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(productResponse);
    }
}