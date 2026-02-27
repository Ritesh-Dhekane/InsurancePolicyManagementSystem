package com.insurance.model;

/*
 Abstract class demonstrating:
 - Abstraction (cannot be instantiated)
 - Encapsulation (private fields)
 */
public abstract class Policy {

    private int policyId;
    private String policyHolderName;
    private double premiumAmount;

    // Constructor
    public Policy(int policyId, String policyHolderName, double premiumAmount) {
        this.policyId = policyId;
        this.policyHolderName = policyHolderName;
        this.premiumAmount = premiumAmount;
    }

    // Getters (Encapsulation)
    public int getPolicyId() {
        return policyId;
    }

    public String getPolicyHolderName() {
        return policyHolderName;
    }

    public double getPremiumAmount() {
        return premiumAmount;
    }

    // Abstract method (Abstraction + Polymorphism)
    public abstract String getPolicyType();

    // Common method
    public void displayPolicy() {
        System.out.println("ID: " + policyId);
        System.out.println("Holder: " + policyHolderName);
        System.out.println("Premium: " + premiumAmount);
        System.out.println("Type: " + getPolicyType());
    }

    @Override
    protected void finalize() throws Throwable {
        System.out.println("Garbage Collector removing Policy object...");
        super.finalize();
    }
}