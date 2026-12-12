package com.adpack.algorithm;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.adpack.model.Campaign;
import com.adpack.model.AllocationResult;

public class KnapsackSolver {

    public AllocationResult solve(
            List<Campaign> campaigns, int budget) {

        if(budget < 0) {
            throw new IllegalArgumentException(
                    "Budget cannot be negative."
            );
        }
        long start = System.nanoTime();

        int n = campaigns.size();

        // Step 1: Create DP table
        double[][] dp = new double[n + 1][budget + 1];
        boolean[][] selected = new boolean[n+1][budget+1];
        // Step 2: Fill DP table
        for (int i = 1; i <= n; i++) {

            Campaign c = campaigns.get(i - 1);

            int cost = c.getCost();
            double revenue = c.getRevenue();

            for (int w = 0; w <= budget; w++) {

                dp[i][w] = dp[i-1][w];

                if (cost <= w) {
                    double include = revenue + dp[i - 1][w - cost];

                    if (include > dp[i][w]) {
                        dp[i][w] = include;
                        selected[i][w] = true;
                    }
                }
            }
        }

        // Step 3: Find selected campaigns
        List<Campaign> result = new ArrayList<>();

        int w = budget;

        for (int i = n; i > 0; i--) {

            if (selected[i][w]) {

                Campaign c = campaigns.get(i - 1);

                result.add(c);

                w = w - c.getCost();
            }
        }

        // Restore original campaign order
        Collections.reverse(result);

        // Step 4: Calculate total cost
        int totalCost = 0;

        for (Campaign c : result) {
            totalCost += c.getCost();
        }

        // Step 5: Get maximum revenue
        double totalRevenue = dp[n][budget];

        long end = System.nanoTime();

        long executionTime = end - start;

        // Step 6: Return result
        return new AllocationResult(
                result,
                totalRevenue,
                totalCost,
                executionTime
        );
    }
}