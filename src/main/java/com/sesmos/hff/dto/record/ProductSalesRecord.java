package com.sesmos.hff.dto.record;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ProductSalesRecord(
        String productId,
        String productName,
        Long quantity,
        Double revenue
) {}