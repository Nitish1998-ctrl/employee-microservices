package com.example.repository;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "product"
)
public interface ProductClient {

    @GetMapping("/products/{id}")
    String getProduct(
            @PathVariable Long id
    );
}
