package com.forms.resolver.soap.service;

import com.forms.resolver.soap.dto.FieldResolutionRequest;
import com.forms.resolver.soap.dto.FieldResolutionResponse;

/**
 * Interface for SOAP field resolution
 */
public interface SoapResolverService {
    FieldResolutionResponse resolveField(FieldResolutionRequest request);
}
