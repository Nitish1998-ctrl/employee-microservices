package com.example.Employee;

import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CircuitBreakerEvents {

    @Autowired
    CircuitBreakerRegistry registry;

    @PostConstruct
    public void init() {

        registry.circuitBreaker("product")
                .getEventPublisher()
                .onStateTransition(event ->
                        System.out.println(
                                "STATE CHANGED : "
                                        + event.getStateTransition()
                        ));
    }
}
