package com.example.riskengine.repository;

import com.example.riskengine.entity.RiskConfig;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RiskConfigRepository extends JpaRepository<RiskConfig, String> {
}
