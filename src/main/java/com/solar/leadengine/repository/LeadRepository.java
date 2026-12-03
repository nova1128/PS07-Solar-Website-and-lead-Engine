package com.solar.leadengine.repository;
import com.solar.leadengine.domain.Lead;
import com.solar.leadengine.domain.PipelineStage;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LeadRepository extends JpaRepository<Lead, Long> {
    List<Lead> findByStageOrderByCreatedAtDesc(PipelineStage stage);
    List<Lead> findByFullNameContainingIgnoreCaseOrEmailContainingIgnoreCase(String name, String email);
}
