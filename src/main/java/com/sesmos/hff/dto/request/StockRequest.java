package com.sesmos.hff.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StockRequest {

    @NotNull(message = "La quantité est requise")
    @Min(value = 0, message = "La quantité ne peut pas être négative")
    private Integer quantity;

    @NotNull(message = "Le seuil d'alerte est requis")
    @Min(value = 0, message = "Le seuil doit être positif")
    private Integer threshold;
}