package com.example.riskengine.util;

import com.example.riskengine.dto.SignalRequestDTO;
import org.apache.commons.codec.digest.DigestUtils;

public class DeviceSignatureUtil {

    public static String generateSignature(SignalRequestDTO s) {

        String raw =
                s.userAgent +
                s.platform +
                s.screenResolution +
                s.timezone +
                s.webglRenderer;

        return DigestUtils.sha256Hex(raw);
    }

}
