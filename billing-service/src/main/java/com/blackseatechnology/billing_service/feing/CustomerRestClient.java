package com.blackseatechnology.billing_service.feing;

import com.blackseatechnology.billing_service.model.Customer;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.hateoas.PagedModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "customer-service")
public interface CustomerRestClient {
    @GetMapping("/api/v1/customers/{id}")
    Customer getCustomerById(@PathVariable Long id);

    @GetMapping("/api/v1/customers")
    PagedModel<Customer> getAllCustomers();
}
