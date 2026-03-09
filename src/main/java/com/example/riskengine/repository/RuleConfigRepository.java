package com.example.riskengine.repository;

import com.example.riskengine.entity.RuleConfig;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RuleConfigRepository extends JpaRepository<RuleConfig, String> {
}
