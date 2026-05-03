package com.sesmos.hff.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.sesmos.hff.dto.record.*;
import lombok.Builder;

import java.util.List;

@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public record DashboardResponse(
        SalesSummaryRecord salesSummary,
        List<ProductSalesRecord> topProducts,
        List<RegionSalesRecord> regionalPerformance,
        EquipmentStatsRecord equipmentStats,
        List<AlertRecord> recentAlerts
) {}