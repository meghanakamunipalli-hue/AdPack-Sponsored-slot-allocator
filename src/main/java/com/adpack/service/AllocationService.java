package com.adpack.service;

import com.adpack.algorithm.GreedySolver;
import com.adpack.algorithm.KnapsackSolver;
import com.adpack.model.AllocationResult;
import com.adpack.model.Campaign;
import org.springframework.stereotype.Service;

import java.util.List;

    @Service
    public class AllocationService {

        private final KnapsackSolver knapsackSolver = new KnapsackSolver();
        private final GreedySolver greedySolver = new GreedySolver();

        public AllocationResult allocate(List<Campaign> campaigns, int budget, String strategy) {
            if ("GREEDY".equalsIgnoreCase(strategy)) {
                return greedySolver.solve(campaigns, budget);
            }
            return knapsackSolver.solve(campaigns, budget);
        }
    }
