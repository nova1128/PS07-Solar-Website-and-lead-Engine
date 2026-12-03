package com.solar.leadengine.estimate;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/estimates")
public class EstimateApiController {
    private final EstimateService estimateService;

    public EstimateApiController(EstimateService estimateService) {
        this.estimateService = estimateService;
    }

    @PostMapping
    public ResponseEntity<EstimateResponse> create(@Valid @RequestBody EstimateRequest request) {
        return ResponseEntity.ok(estimateService.calculate(request));
    }
}
