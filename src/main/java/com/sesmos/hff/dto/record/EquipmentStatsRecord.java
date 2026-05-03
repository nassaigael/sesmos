package com.sesmos.hff.dto.record;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record EquipmentStatsRecord(
        Long total,
        Long active,
        Long maintenance,
        Long down,
        Double availabilityRate
) {}