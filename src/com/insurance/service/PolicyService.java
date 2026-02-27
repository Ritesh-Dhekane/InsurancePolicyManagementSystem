package com.insurance.service;

import com.insurance.model.Policy;
import java.util.List;

public interface PolicyService {

    void addPolicy(Policy policy);

    List<Policy> getAllPolicies();
}