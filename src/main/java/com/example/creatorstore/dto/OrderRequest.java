package com.example.creatorstore.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderRequest {
    @NotBlank(message = "Customer name is Required")
    private String customerName;

    @NotBlank(message = "Customer name is Required")
    @Email(message = "Enter a valid Email")
    private String customerEmail;

    @Valid
    @NotEmpty(message = "Order must contain at least one Item")
    private List<OrderItemRequest> items;
}
