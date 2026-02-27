package com.insurance.model;

public class HealthPolicy extends Policy {

    private double coverageAmount;

    public HealthPolicy(int policyId, String holder, double premium, double coverageAmount) {
        super(policyId, holder, premium);
        this.coverageAmount = coverageAmount;
    }

    public double getCoverageAmount() {
        return coverageAmount;
    }

    @Override
    public String getPolicyType() {
        return "Health Policy";
    }
}