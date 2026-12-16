
package com.assints.agent.dto.analysis;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;

public record AccidentAnalysis(
    @JsonPropertyDescription("List of identified accidents")
    List<String> identifyedAccidents,

    @JsonPropertyDescription("List of possible conditions")
    List<PosibleCondition> posibleConditions,

    @JsonPropertyDescription("Severity of the accident")
    Urgency urgencyLevel,

    @JsonPropertyDescription
    String recomendation

) {}
  