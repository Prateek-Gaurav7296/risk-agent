package com.example.riskengine.service;

import com.example.riskengine.entity.RiskConfig;
import com.example.riskengine.entity.RuleConfig;
import com.example.riskengine.repository.RiskConfigRepository;
import com.example.riskengine.repository.RuleConfigRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ConfigService {

    @Autowired
    private RuleConfigRepository ruleConfigRepository;

    @Autowired
    private RiskConfigRepository riskConfigRepository;

    public int getRuleWeight(String ruleId, int defaultWeight) {
        Optional<RuleConfig> config = ruleConfigRepository.findById(ruleId);
        if (config.isPresent() && config.get().isEnabled()) {
            return config.get().getRiskWeight();
        } else if (config.isPresent() && !config.get().isEnabled()) {
            return 0; // Disabled rule
        }
        return defaultWeight;
    }

    public int getGlobalConfig(String configKey, int defaultValue) {
        return riskConfigRepository.findById(configKey)
                .map(RiskConfig::getConfigValue)
                .orElse(defaultValue);
    }
    
    public boolean isRuleEnabled(String ruleId) {
        return ruleConfigRepository.findById(ruleId)
                .map(RuleConfig::isEnabled)
                .orElse(true);
    }
}
