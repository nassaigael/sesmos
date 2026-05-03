package com.sesmos.hff.dto.request;

import com.sesmos.hff.entity.enums.EquipmentStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EquipmentRequest {

    @NotBlank(message = "Le nom de l'équipement est requis")
    private String name;

    private String serialNumber;

    @NotNull(message = "Le statut est requis")
    private EquipmentStatus status;

    private String imageUrl;

    private String productId;

    private String regionId;
}