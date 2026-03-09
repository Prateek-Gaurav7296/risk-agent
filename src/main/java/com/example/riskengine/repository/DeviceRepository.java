package com.example.riskengine.repository;

import com.example.riskengine.entity.UserDeviceFingerprint;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DeviceRepository extends JpaRepository<UserDeviceFingerprint, Long> {

    Optional<UserDeviceFingerprint> findByUserIdAndDeviceSignature(
            String userId,
            String deviceSignature
    );

}
