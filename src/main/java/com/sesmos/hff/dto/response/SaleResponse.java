package com.sesmos.hff.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SaleResponse {
    private String id;
    private LocalDateTime date;
    private Integer quantity;
    private Double unitPrice;
    private Double totalPrice;
    private UserResponse user;
    private ProductResponse product;
    private RegionResponse region;
}