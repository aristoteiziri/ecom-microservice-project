package com.blackseatechnology.billing_service.feing;


import com.blackseatechnology.billing_service.model.Product;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.hateoas.PagedModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "inventory-service")
public interface ProductRestClient {
    @GetMapping("/api/v1/products/{id}")
    Product getProductById(@PathVariable Long id);

    @GetMapping("/api/v1/products")
    PagedModel<Product> getAllProducts();
}
