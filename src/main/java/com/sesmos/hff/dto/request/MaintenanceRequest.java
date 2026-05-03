package com.sesmos.hff.dto.request;


import com.sesmos.hff.entity.enums.MaintenanceStatus;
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
public class MaintenanceRequest {

    private String type;

    private String description;

    @NotNull(message = "Le statut est requis")
    private MaintenanceStatus status;

    private LocalDateTime startDate;

    private LocalDateTime endDate;

    @NotNull(message = "L'ID de l'équipement est requis")
    private String equipmentId;

    private String technicianId;
}