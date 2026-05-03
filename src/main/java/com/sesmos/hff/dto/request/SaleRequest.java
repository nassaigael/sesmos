package com.sesmos.hff.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SaleRequest {

    @NotNull(message = "La date est requise")
    private LocalDateTime date;

    @NotNull(message = "La quantité est requise")
    @Min(value = 1, message = "La quantité doit être au moins 1")
    private Integer quantity;

    @NotNull(message = "Le prix unitaire est requis")
    @Min(value = 0, message = "Le prix unitaire doit être positif")
    private Double unitPrice;

    @NotNull(message = "L'ID du produit est requis")
    private String productId;

    @NotNull(message = "L'ID de la région est requis")
    private String regionId;
}