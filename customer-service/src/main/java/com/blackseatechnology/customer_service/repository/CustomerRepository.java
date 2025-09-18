package com.blackseatechnology.customer_service.repository;

import com.blackseatechnology.customer_service.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
//import org.springframework.data.repository.CrudRepository;

@RepositoryRestResource
public interface CustomerRepository extends JpaRepository<Customer,Integer> {
}
