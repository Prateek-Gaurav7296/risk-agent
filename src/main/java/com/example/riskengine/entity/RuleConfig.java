package com.example.riskengine.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "rule_configuration")
public class RuleConfig {

    @Id
    private String ruleId;
    
    private String ruleName;
    
    private int riskWeight;
    
    private boolean enabled;

    // Getters and Setters
    public String getRuleId() { return ruleId; }
    public void setRuleId(String ruleId) { this.ruleId = ruleId; }

    public String getRuleName() { return ruleName; }
    public void setRuleName(String ruleName) { this.ruleName = ruleName; }

    public int getRiskWeight() { return riskWeight; }
    public void setRiskWeight(int riskWeight) { this.riskWeight = riskWeight; }

    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean enabled) { this.enabled = enabled; }
}
