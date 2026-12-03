package com.solar.leadengine.leads;

import com.solar.leadengine.domain.Lead;
import com.solar.leadengine.domain.PipelineStage;
import com.solar.leadengine.domain.RoofEstimate;
import com.solar.leadengine.repository.LeadRepository;
import com.solar.leadengine.repository.RoofEstimateRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class LeadServiceTest {
    private LeadRepository leadRepository;
    private RoofEstimateRepository estimateRepository;
    private LeadService service;
    private RoofEstimate estimate;

    @BeforeEach
    void setUp() {
        leadRepository = mock(LeadRepository.class);
        estimateRepository = mock(RoofEstimateRepository.class);
        service = new LeadService(leadRepository, estimateRepository, new LeadSpamGuard());
        estimate = new RoofEstimate();
    }

    @Test
    void createsLeadAndAssociatesEstimate() {
        LeadRequest request = validRequest();
        when(estimateRepository.findById(42L)).thenReturn(Optional.of(estimate));
        when(leadRepository.save(any(Lead.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Lead saved = service.create(request);

        assertEquals("Riya Sharma", saved.getFullName());
        assertEquals("riya@example.com", saved.getEmail());
        assertEquals(PipelineStage.NEW, saved.getStage());
        assertSame(estimate, saved.getEstimate());
        verify(leadRepository).save(any(Lead.class));
    }

    @Test
    void rejectsHoneypotSubmission() {
        LeadRequest request = validRequest();
        request.setWebsite("https://spam.example");

        assertThrows(IllegalArgumentException.class, () -> service.create(request));
        verifyNoInteractions(estimateRepository, leadRepository);
    }

    @Test
    void rejectsUnknownEstimate() {
        when(estimateRepository.findById(42L)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> service.create(validRequest()));
        verify(leadRepository, never()).save(any());
    }

    @Test
    void returnsAllLeadsWhenSearchIsBlank() {
        when(leadRepository.findAll()).thenReturn(List.of(new Lead()));

        assertEquals(1, service.search("  ").size());
        verify(leadRepository).findAll();
    }

    @Test
    void updatesLeadPipelineStage() {
        Lead lead = new Lead();
        when(leadRepository.findById(7L)).thenReturn(Optional.of(lead));
        when(leadRepository.save(lead)).thenReturn(lead);

        Lead updated = service.changeStage(7L, PipelineStage.CONTACTED);

        assertEquals(PipelineStage.CONTACTED, updated.getStage());
        verify(leadRepository).save(lead);
    }

    @Test
    void rejectsStageChangeForUnknownLead() {
        when(leadRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class,
                () -> service.changeStage(999L, PipelineStage.WON));
    }

    private LeadRequest validRequest() {
        LeadRequest request = new LeadRequest();
        request.setFullName(" Riya Sharma ");
        request.setEmail("RIYA@example.com");
        request.setPhone("9876543210");
        request.setCity("Mathura");
        request.setMessage("Please contact me");
        request.setEstimateId(42L);
        return request;
    }
}
