package com.example.Employee;

import com.example.repository.ProductClient;
import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductServiceClient {


    private final ProductClient client;

    @Retry(name = "product")
    @RateLimiter(name = "product")
    @Bulkhead(
            name = "product",
            type = Bulkhead.Type.SEMAPHORE
    )
    @CircuitBreaker(
            name = "product",
            fallbackMethod = "productFallback"
    )
    public String fetchProduct(
            Long id
    ) {

        System.out.println("Calling Product Service");
        return client.getProduct(id);
    }

    public String productFallback(
            Long id,
            Exception ex
    ) {

        System.out.println("Falling back Product Service");
        return "Product Service Temporarily Unavailable";
    }
}
