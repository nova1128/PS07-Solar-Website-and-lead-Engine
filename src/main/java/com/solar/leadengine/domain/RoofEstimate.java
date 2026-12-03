package com.solar.leadengine.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class RoofEstimate {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    private double roofAreaSqM;
    private int panelCount;
    private double systemSizeKw;
    private double monthlyGenerationKwh;
    private double estimatedCost;
    private double monthlySavings;
    @Lob private String polygonJson;
    private LocalDateTime createdAt = LocalDateTime.now();

    public Long getId(){return id;} public double getRoofAreaSqM(){return roofAreaSqM;}
    public void setRoofAreaSqM(double v){roofAreaSqM=v;} public int getPanelCount(){return panelCount;}
    public void setPanelCount(int v){panelCount=v;} public double getSystemSizeKw(){return systemSizeKw;}
    public void setSystemSizeKw(double v){systemSizeKw=v;} public double getMonthlyGenerationKwh(){return monthlyGenerationKwh;}
    public void setMonthlyGenerationKwh(double v){monthlyGenerationKwh=v;} public double getEstimatedCost(){return estimatedCost;}
    public void setEstimatedCost(double v){estimatedCost=v;} public double getMonthlySavings(){return monthlySavings;}
    public void setMonthlySavings(double v){monthlySavings=v;} public String getPolygonJson(){return polygonJson;}
    public void setPolygonJson(String v){polygonJson=v;} public LocalDateTime getCreatedAt(){return createdAt;}
}
