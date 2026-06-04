package com.example.product.models;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeEvent {

    private Long id;
    private String name;
    private String department;
    private String productName;


}
