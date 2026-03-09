package com.example.riskengine.service;

import com.example.riskengine.dto.RuleResult;
import com.example.riskengine.dto.SignalRequestDTO;
import org.springframework.stereotype.Component;

@Component
public class WebDriverRule implements RiskRule {

    private static final String RULE_ID = "AUTOMATION_WEBDRIVER";

    @Override
    public String getRuleId() {
        return RULE_ID;
    }

    @Override
    public RuleResult evaluate(SignalRequestDTO signals) {

        RuleResult result = new RuleResult();
        result.setRuleId(RULE_ID);

        if (Boolean.TRUE.equals(signals.webdriver)) {
            result.setTriggered(true);
            result.setReason("Browser automation detected via webdriver flag");
        }

        return result;
    }
}
