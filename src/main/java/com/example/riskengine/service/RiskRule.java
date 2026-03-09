package com.example.riskengine.service;

import com.example.riskengine.dto.RuleResult;
import com.example.riskengine.dto.SignalRequestDTO;

public interface RiskRule {

    String getRuleId();
    
    RuleResult evaluate(SignalRequestDTO signals);

}
