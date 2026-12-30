package com.joao.productcrud.restcontrollers;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping(path = {"products"})
public class ProductRestController {

    @PostMapping
    public ResponseEntity<Long> create(@RequestBody ProductRequest productRequest){
        log.info("REQ: {}", productRequest);
        return ResponseEntity.ok(1L);
    }
}
