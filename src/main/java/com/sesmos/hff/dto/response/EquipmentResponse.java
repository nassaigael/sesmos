package com.sesmos.hff.dto.response;

import com.sesmos.hff.entity.enums.EquipmentStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EquipmentResponse {
    private String id;
    private String name;
    private String serialNumber;
    private EquipmentStatus status;
    private String imageUrl;
    private ProductResponse product;
    private RegionResponse region;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}