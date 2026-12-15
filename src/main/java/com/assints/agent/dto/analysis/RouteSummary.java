
package com.assints.agent.dto.analysis;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;

public record RouteSummary(
    @JsonPropertyDescription("Name of the route")
    String origin,

    @JsonPropertyDescription("Destination of the route")
    String destination,

    @JsonPropertyDescription("Estimated time of arrival in minutes")
    Severity severity,

    @JsonPropertyDescription("Urgency of the route")
    Urgency urgency
) {}
  