package com.solar.leadengine.estimate;

import com.solar.leadengine.domain.RoofEstimate;
import com.solar.leadengine.repository.RoofEstimateRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EstimateService {
    private static final double USABLE_ROOF_FACTOR = 0.80;
    private static final double AREA_PER_PANEL_SQM = 2.0;
    private static final double PANEL_CAPACITY_KW = 0.55;
    private static final double DEFAULT_TARIFF_PER_KWH = 8.0;

    private final RoofEstimateRepository repository;
    @Value("${app.estimate.price-per-kw:65000}") private double pricePerKw;
    @Value("${app.estimate.monthly-units-per-kw:120}") private double unitsPerKw;
    @Value("${app.estimate.electricity-tariff:8}") private double tariffPerKwh = DEFAULT_TARIFF_PER_KWH;

    public EstimateService(RoofEstimateRepository repository) { this.repository = repository; }

    @Transactional
    public EstimateResponse calculate(EstimateRequest request) {
        if (request.getRoofAreaSqM() <= 0 || !Double.isFinite(request.getRoofAreaSqM())) {
            throw new IllegalArgumentException("Roof area must be a finite positive number");
        }
        double roofArea = request.getRoofAreaSqM();
        double usableArea = roofArea * USABLE_ROOF_FACTOR;
        int panels = (int) Math.floor(usableArea / AREA_PER_PANEL_SQM);
        double systemKw = panels * PANEL_CAPACITY_KW;
        double generation = systemKw * unitsPerKw;
        double cost = systemKw * pricePerKw;
        double savings = generation * tariffPerKwh;

        RoofEstimate entity = new RoofEstimate();
        entity.setRoofAreaSqM(roofArea);
        entity.setPanelCount(panels);
        entity.setSystemSizeKw(systemKw);
        entity.setMonthlyGenerationKwh(generation);
        entity.setEstimatedCost(cost);
        entity.setMonthlySavings(savings);
        entity.setPolygonJson(request.getPolygonJson());
        RoofEstimate saved = repository.save(entity);

        return new EstimateResponse(saved.getId(), roofArea, usableArea, panels,
                systemKw, generation, cost, savings);
    }
}
