package com.joao.productcrud.restcontrollers;

import com.joao.productcrud.dtos.ProductRequest;
import com.joao.productcrud.dtos.ProductResponse;
import com.joao.productcrud.services.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping(path = {"products"})
@RequiredArgsConstructor
public class ProductRestController {
    private final CreateProductService createProductService;
    private final ListAllProductService listAllProductService;
    private final GetByIdProductService getByIdProductService;
    private final UpdateByIdProductService updateByIdProductService;
    private final DeleteByIdProductService deleteByIdProductService;

    @PostMapping
    public ResponseEntity<Long> create(@RequestBody ProductRequest productRequest){
        log.info("REQ: {}", productRequest);
        return this.createProductService.create(productRequest);
    }

    @GetMapping
    public ResponseEntity<List<ProductResponse>> listAll() {
        return this.listAllProductService.listAll();
    }
    @GetMapping(path = "/{id}")
    public ResponseEntity <ProductResponse> getById(@PathVariable Long id) {
        return this.getByIdProductService.getById(id);
    }

    @PutMapping(path = "/{id}")
    public ResponseEntity <Void> update(@PathVariable Long id, @RequestBody ProductRequest productRequest) {
        return this.updateByIdProductService.update(id, productRequest);
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity <Void> delete(@PathVariable Long id) {
        return this.deleteByIdProductService.delete(id);
    }
}
