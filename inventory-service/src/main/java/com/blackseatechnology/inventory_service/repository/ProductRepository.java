package com.blackseatechnology.inventory_service.repository;

import com.blackseatechnology.inventory_service.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
//import org.springframework.data.repository.CrudRepository;

@RepositoryRestResource
public interface ProductRepository extends JpaRepository<Product,Long> {
}
