package com.example.riskengine.service;

import com.example.riskengine.dto.SignalRequestDTO;
import com.example.riskengine.entity.UserDeviceFingerprint;
import com.example.riskengine.repository.DeviceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;

@Service
public class DeviceFingerprintService {

    @Autowired
    DeviceRepository repository;

    public boolean isKnownDevice(String userId, String signature){

        return repository
                .findByUserIdAndDeviceSignature(userId, signature)
                .isPresent();
    }

    public void registerDevice(
            String userId,
            String signature,
            SignalRequestDTO signals){

        UserDeviceFingerprint device =
                new UserDeviceFingerprint();

        device.setUserId(userId);
        device.setDeviceSignature(signature);
        device.setUserAgent(signals.userAgent);
        device.setPlatform(signals.platform);
        device.setScreenResolution(signals.screenResolution);
        device.setTimezone(signals.timezone);
        device.setFirstSeen(new Timestamp(System.currentTimeMillis()));
        device.setLastSeen(new Timestamp(System.currentTimeMillis()));
        device.setTrusted(false);

        repository.save(device);
    }

}
