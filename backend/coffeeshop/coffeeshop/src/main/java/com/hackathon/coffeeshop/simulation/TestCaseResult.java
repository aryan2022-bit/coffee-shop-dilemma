package com.hackathon.coffeeshop.simulation;

public class TestCaseResult {

    public int testCase;
    public double avgWait;
    public double b1;
    public double b2;
    public double b3;
    public int complaints;

    public TestCaseResult(int testCase, double avgWait,
                          double b1, double b2, double b3, int complaints) {
        this.testCase = testCase;
        this.avgWait = avgWait;
        this.b1 = b1;
        this.b2 = b2;
        this.b3 = b3;
        this.complaints = complaints;
    }
}
