package com.blackseatechnology.inventory_service.entities;


import org.springframework.data.rest.core.config.Projection;

@Projection(name="name", types = Product.class)

public interface ProductProjectionName {
    String getName();
}
