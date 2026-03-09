package com.example.riskengine.service;

import com.example.riskengine.dto.RuleResult;
import com.example.riskengine.dto.SignalRequestDTO;
import org.springframework.stereotype.Component;

@Component
public class HeadlessBrowserRule implements RiskRule {

    private static final String RULE_ID = "HEADLESS_BROWSER";

    @Override
    public String getRuleId() {
        return RULE_ID;
    }

    @Override
    public RuleResult evaluate(SignalRequestDTO signals) {

        RuleResult result = new RuleResult();
        result.setRuleId(RULE_ID);

        if (signals.userAgent != null &&
            signals.userAgent.contains("HeadlessChrome")) {

            result.setTriggered(true);
            result.setReason("Headless Chrome detected in user agent");
        }

        return result;
    }
}
