package com.sesmos.hff.dto.response;

import com.sesmos.hff.entity.enums.MaintenanceStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MaintenanceResponse {
    private String id;
    private String type;
    private String description;
    private MaintenanceStatus status;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private EquipmentResponse equipment;
    private UserResponse technician;
    private LocalDateTime createdAt;
}