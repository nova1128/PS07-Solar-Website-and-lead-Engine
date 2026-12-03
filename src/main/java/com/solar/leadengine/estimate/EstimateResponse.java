package com.solar.leadengine.estimate;

public record EstimateResponse(
        Long id, double roofAreaSqM, double usableAreaSqM, int panelCount,
        double systemSizeKw, double monthlyGenerationKwh,
        double estimatedCost, double monthlySavings) {
}
