package com.example.riskengine.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "risk_configuration")
public class RiskConfig {

    @Id
    private String configKey;
    
    private int configValue;

    // Getters and Setters
    public String getConfigKey() { return configKey; }
    public void setConfigKey(String configKey) { this.configKey = configKey; }

    public int getConfigValue() { return configValue; }
    public void setConfigValue(int configValue) { this.configValue = configValue; }
}
