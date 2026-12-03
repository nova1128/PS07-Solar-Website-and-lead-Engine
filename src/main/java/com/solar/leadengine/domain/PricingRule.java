package com.solar.leadengine.domain;

import jakarta.persistence.*;

@Entity
public class PricingRule {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    private String name;
    private double pricePerKw = 65000;
    private double monthlyUnitsPerKw = 120;
    private double electricityRate = 8.0;
    private boolean active = true;
    public Long getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;}
    public double getPricePerKw(){return pricePerKw;} public void setPricePerKw(double v){pricePerKw=v;}
    public double getMonthlyUnitsPerKw(){return monthlyUnitsPerKw;} public void setMonthlyUnitsPerKw(double v){monthlyUnitsPerKw=v;}
    public double getElectricityRate(){return electricityRate;} public void setElectricityRate(double v){electricityRate=v;}
    public boolean isActive(){return active;} public void setActive(boolean v){active=v;}
}
