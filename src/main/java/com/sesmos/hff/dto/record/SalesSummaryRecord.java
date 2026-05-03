package com.sesmos.hff.dto.record;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record SalesSummaryRecord(
        Double totalRevenue,
        Double dailyRevenue,
        Double weeklyRevenue,
        Double monthlyRevenue,
        Double yearlyRevenue,
        Long totalSales,
        Double growthRate
) {}