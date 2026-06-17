package com.example.creatorstore.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.springframework.beans.factory.annotation.Value;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItemRequest {
    @NotNull(message = "Product Id is Required")
    private Long productId;

    @NotNull(message = "Quantity is Required")
    @Min(value = 1, message = "Quantity must be atleast than 1")
    private Integer quantity;



}
