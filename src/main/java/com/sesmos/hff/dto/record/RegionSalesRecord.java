package com.sesmos.hff.dto.record;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record RegionSalesRecord(
        String regionId,
        String regionName,
        Double revenue,
        Double latitude,
        Double longitude
) {}