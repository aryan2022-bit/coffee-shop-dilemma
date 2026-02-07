package com.hackathon.coffeeshop.simulation;

import java.util.List;

public class StatsResponse {
    public List<TestCaseResult> results;

    public StatsResponse(List<TestCaseResult> results) {
        this.results = results;
    }
}
