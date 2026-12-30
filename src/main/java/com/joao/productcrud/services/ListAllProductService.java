package com.joao.productcrud.services;

import com.joao.productcrud.dtos.ProductResponse;
import com.joao.productcrud.repositories.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ListAllProductService {
    private final ProductRepository productRepository;

    public ResponseEntity<List<ProductResponse>> listAll() {

        List<ProductResponse> productList = this.productRepository.findAll()
                .stream()
                .map(product -> {
                    ProductResponse productResponse = new ProductResponse();

                    productResponse.setId(product.getId());
                    productResponse.setName(product.getName());
                    productResponse.setPrice(product.getPrice());
                    productResponse.setQuantity(product.getQuantity());

                    return productResponse;
                }).toList();


        return ResponseEntity.ok(productList);
    }
}
