package com.solar.leadengine.leads;

import com.solar.leadengine.domain.Lead;
import com.solar.leadengine.domain.PipelineStage;
import com.solar.leadengine.domain.RoofEstimate;
import com.solar.leadengine.repository.LeadRepository;
import com.solar.leadengine.repository.RoofEstimateRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class LeadService {
    private final LeadRepository leads;
    private final RoofEstimateRepository estimates;
    private final LeadSpamGuard spamGuard;

    public LeadService(LeadRepository leads,
                       RoofEstimateRepository estimates,
                       LeadSpamGuard spamGuard) {
        this.leads = leads;
        this.estimates = estimates;
        this.spamGuard = spamGuard;
    }

    @Transactional
    public Lead create(LeadRequest request) {
        spamGuard.verify(request);

        RoofEstimate estimate = estimates.findById(request.getEstimateId())
                .orElseThrow(() -> new IllegalArgumentException("Estimate not found"));

        Lead lead = new Lead();
        lead.setFullName(request.getFullName().trim());
        lead.setEmail(request.getEmail().trim().toLowerCase());
        lead.setPhone(request.getPhone().trim());
        lead.setCity(request.getCity());
        lead.setMessage(request.getMessage());
        lead.setEstimate(estimate);
        lead.setStage(PipelineStage.NEW);
        return leads.save(lead);
    }

    @Transactional(readOnly = true)
    public List<Lead> search(String query) {
        if (query == null || query.isBlank()) {
            return leads.findAll();
        }
        String term = query.trim();
        return leads.findByFullNameContainingIgnoreCaseOrEmailContainingIgnoreCase(term, term);
    }

    @Transactional
    public Lead changeStage(Long id, PipelineStage stage) {
        if (stage == null) {
            throw new IllegalArgumentException("Pipeline stage is required");
        }
        Lead lead = leads.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Lead not found"));
        lead.setStage(stage);
        return leads.save(lead);
    }
}
