package com.example.riskengine.service;

import com.example.riskengine.dto.RiskResult;
import com.example.riskengine.dto.SignalRequestDTO;
import com.example.riskengine.util.DeviceSignatureUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class RiskEngineService {

    @Autowired
    MalwareRuleEngine malwareRuleEngine;

    @Autowired
    DeviceFingerprintService deviceService;
    
    @Autowired
    ConfigService configService;

    public RiskResult evaluateRisk(
            String userId,
            SignalRequestDTO signals){

        String signature =
                DeviceSignatureUtil.generateSignature(signals);

        boolean knownDevice =
                deviceService.isKnownDevice(userId, signature);

        RiskResult result =
                malwareRuleEngine.evaluate(signals);

        if(!knownDevice){
            if (result.getReasons() == null) {
                result.setReasons(new ArrayList<>());
            }
            
            // Dynamic score for new devices
            int newDeviceScore = configService.getGlobalConfig("NEW_DEVICE_SCORE", 20);
            
            result.getReasons().add("New device detected (+" + newDeviceScore + ")");
            result.setRiskScore(result.getRiskScore() + newDeviceScore);
            
            // Re-evaluate decision based on updated score
            int blockThreshold = configService.getGlobalConfig("THRESHOLD_BLOCK", 100);
            int stepUpThreshold = configService.getGlobalConfig("THRESHOLD_STEP_UP", 70);
            
            if(result.getRiskScore() >= blockThreshold)
                result.setDecision("BLOCK");
            else if(result.getRiskScore() >= stepUpThreshold)
                result.setDecision("STEP_UP");

            deviceService.registerDevice(
                    userId,
                    signature,
                    signals
            );
        }

        return result;
    }

}
