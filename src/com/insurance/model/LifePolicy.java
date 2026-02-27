package com.insurance.model;

public class LifePolicy extends Policy {

    private int termYears;

    public LifePolicy(int policyId, String holder, double premium, int termYears) {
        super(policyId, holder, premium);
        this.termYears = termYears;
    }

    public int getTermYears() {
        return termYears;
    }

    @Override
    public String getPolicyType() {
        return "Life Policy";
    }
}