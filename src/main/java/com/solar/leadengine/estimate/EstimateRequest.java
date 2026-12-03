package com.solar.leadengine.estimate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class EstimateRequest {
    @Positive(message = "Roof area must be greater than zero")
    private double roofAreaSqM;

    @NotBlank(message = "Roof polygon is required")
    private String polygonJson;

    public double getRoofAreaSqM() { return roofAreaSqM; }
    public void setRoofAreaSqM(double roofAreaSqM) { this.roofAreaSqM = roofAreaSqM; }
    public String getPolygonJson() { return polygonJson; }
    public void setPolygonJson(String polygonJson) { this.polygonJson = polygonJson; }
}
