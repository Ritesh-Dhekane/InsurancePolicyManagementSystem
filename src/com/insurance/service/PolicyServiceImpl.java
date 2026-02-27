package com.insurance.service;

import com.insurance.model.Policy;
import java.util.ArrayList;
import java.util.List;

/*
 Implements interface -> Polymorphism
 */
public class PolicyServiceImpl implements PolicyService {

    private List<Policy> policies = new ArrayList<>();
    private int currentId = 1;   // Auto ID generator

    @Override
    public void addPolicy(Policy policy) {
        policies.add(policy);
    }

    @Override
    public List<Policy> getAllPolicies() {
        return policies;
    }

    // Method to generate new ID
    public int generatePolicyId() {
        return currentId++;
    }
}