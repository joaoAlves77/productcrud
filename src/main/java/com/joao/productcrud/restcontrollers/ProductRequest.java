package com.joao.productcrud.restcontrollers;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

@ToString
@Getter
@Setter
public class ProductRequest {
    private String name;
    private BigDecimal price;
    private Integer quantity;
}
