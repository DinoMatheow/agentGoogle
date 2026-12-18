package com.assints.agent.dto.analysis;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;

public record PosibleCondition(
    @JsonPropertyDescription("Type of accident")
    String accidentType,
    @JsonPropertyDescription("Description of the condition")
    String description,
    @JsonPropertyDescription("Severity of the condition")
    Severity severity
) {
    
}
