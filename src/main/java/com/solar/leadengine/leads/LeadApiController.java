package com.solar.leadengine.leads;

import com.solar.leadengine.domain.Lead;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/leads")
public class LeadApiController {
    private final LeadService service;

    public LeadApiController(LeadService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> create(@Valid @RequestBody LeadRequest request) {
        Lead lead = service.create(request);
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("id", lead.getId());
        response.put("stage", lead.getStage().name());
        response.put("message", "Lead submitted successfully");
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<Lead>> search(@RequestParam(required = false) String q) {
        return ResponseEntity.ok(service.search(q));
    }

    @PatchMapping("/{id}/stage")
    public ResponseEntity<Map<String, String>> updateStage(
            @PathVariable Long id,
            @Valid @RequestBody StageUpdateRequest request) {
        service.changeStage(id, request.getStage());
        return ResponseEntity.ok(Map.of("status", "updated",
                "stage", request.getStage().name()));
    }
}
