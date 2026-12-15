package com.assints.agent.service;

import java.util.List;

import com.assints.agent.dto.analysis.RouteSummary;

public interface AnalysisServices {
    RouteSummary summarizeRoute(String route, String model);

    List<RouteSummary> listRelateCondition(List<String> routes, String model);
    
}
