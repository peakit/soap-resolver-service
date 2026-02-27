package com.forms.resolver.soap.service;

import com.forms.resolver.soap.dto.FieldResolutionRequest;
import com.forms.resolver.soap.dto.FieldResolutionResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
 * Implementation of SOAP Resolver Service
 * Mocks SOAP calls to upstream systems
 */
@Slf4j
@Service
public class SoapResolverServiceImpl implements SoapResolverService {

    /**
     * Mock policy data source (represents data from upstream Policy System)
     */
    private static final Map<String, Map<String, String>> POLICY_DATABASE = new HashMap<>();

    static {
        // Mock policy records
        Map<String, String> policy1 = new HashMap<>();
        policy1.put("DEF", "POL-2024-001");
        policy1.put("POLICY_NUMBER", "POL-2024-001");
        policy1.put("STATUS", "ACTIVE");
        policy1.put("EFFECTIVE_DATE", "2024-01-15");
        policy1.put("EXPIRY_DATE", "2025-01-14");
        policy1.put("PREMIUM_AMOUNT", "1200.00");
        POLICY_DATABASE.put("POL-2024-001", policy1);

        Map<String, String> policy2 = new HashMap<>();
        policy2.put("DEF", "POL-2024-002");
        policy2.put("POLICY_NUMBER", "POL-2024-002");
        policy2.put("STATUS", "ACTIVE");
        policy2.put("EFFECTIVE_DATE", "2024-02-01");
        policy2.put("EXPIRY_DATE", "2025-01-31");
        policy2.put("PREMIUM_AMOUNT", "1500.00");
        POLICY_DATABASE.put("POL-2024-002", policy2);

        Map<String, String> policy3 = new HashMap<>();
        policy3.put("DEF", "POL-2024-003");
        policy3.put("POLICY_NUMBER", "POL-2024-003");
        policy3.put("STATUS", "INACTIVE");
        policy3.put("EFFECTIVE_DATE", "2023-06-15");
        policy3.put("EXPIRY_DATE", "2024-06-14");
        policy3.put("PREMIUM_AMOUNT", "950.00");
        POLICY_DATABASE.put("POL-2024-003", policy3);
    }

    @Override
    public FieldResolutionResponse resolveField(FieldResolutionRequest request) {
        log.info("Resolving policy field with fieldName: {} for resourceId: {}", 
            request.getFieldName(), request.getResourceId());

        String fieldName = request.getFieldName();
        String resourceId = request.getResourceId();

        // Mock SOAP call to upstream Policy System
        Map<String, String> policyData = fetchFromPolicySystemSOAP(resourceId);

        if (policyData == null) {
            log.warn("Policy not found: {}", resourceId);
            return FieldResolutionResponse.builder()
                    .success(false)
                .message("Policy not found: " + resourceId)
                    .fieldName(fieldName)
                    .build();
        }

        String value = policyData.get(fieldName);
        if (value == null) {
            log.warn("Field {} not found for policy {}", fieldName, resourceId);
            return FieldResolutionResponse.builder()
                    .success(false)
                .message(String.format("Field %s not found for policy %s", fieldName, resourceId))
                    .fieldName(fieldName)
                    .build();
        }

        log.info("Successfully resolved field {} to value: {}", fieldName, value);
        return FieldResolutionResponse.builder()
                .success(true)
                .message("Field resolved successfully")
                .fieldName(fieldName)
                .value(value)
                .build();
    }

    /**
     * Mock SOAP call to upstream Policy System
     * In real implementation, this would invoke SOAP webservice of Policy System
     * using tools like Apache CXF or Spring Web Services
     */
    private Map<String, String> fetchFromPolicySystemSOAP(String resourceId) {
        log.debug("Mock SOAP call to Policy System for resourceId: {}", resourceId);
        
        // Simulate SOAP call delay
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Return mock policy data
        return POLICY_DATABASE.getOrDefault(resourceId, null);
    }
}
