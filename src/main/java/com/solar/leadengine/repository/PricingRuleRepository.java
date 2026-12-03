package com.solar.leadengine.repository;
import com.solar.leadengine.domain.PricingRule;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PricingRuleRepository extends JpaRepository<PricingRule, Long> {
    java.util.Optional<PricingRule> findFirstByActiveTrue();
}
