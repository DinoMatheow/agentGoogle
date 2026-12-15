
package com.assints.agent.dto.analysis;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;

public record RouteSummary(
    @JsonPropertyDescription
    String origin,

    @JsonPropertyDescription
    String destination,

    @JsonPropertyDescription
    Severity severity,

    @JsonPropertyDescription
    Urgency urgency
) {}
  