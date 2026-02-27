package com.forms.resolver.soap.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Request to resolve a SOAP field
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FieldResolutionRequest {
    private String fieldName;
    private String resourceId;
}
