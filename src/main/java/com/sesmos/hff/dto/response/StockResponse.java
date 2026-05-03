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
public class StockResponse {
    private String id;
    private Integer quantity;
    private Integer threshold;
    private boolean isCritical;
    private ProductResponse product;
    private LocalDateTime updatedAt;
}
