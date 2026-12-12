package com.adpack;
import java.util.ArrayList;
import java.util.List;

import com.adpack.algorithm.KnapsackSolver;
import com.adpack.algorithm.GreedySolver;
import com.adpack.model.AllocationResult;
import com.adpack.model.Campaign;

public class Benchmark {

    public static void runBenchmarks() {

        System.out.println("\n================================");
        System.out.println("       ADPACK BENCHMARK");
        System.out.println("================================");

        // Create sample campaigns
        List<Campaign> campaigns = new ArrayList<>();

        for (int i = 1; i <= 100; i++) {

            int cost = 100 + (i * 17) % 400;
            double revenue = 200 + (i * 31) % 1000;

            campaigns.add(
                    new Campaign("C" + i, cost, revenue)
            );
        }

        int budget = 10000;

        KnapsackSolver dp = new KnapsackSolver();
        GreedySolver greedy = new GreedySolver();

        // Execute Dynamic Programming
        AllocationResult dpResult =
                dp.solve(campaigns, budget);

        // Execute Greedy
        AllocationResult greedyResult =
                greedy.solve(campaigns, budget);

        // Display results
        System.out.println("\nDynamic Programming:");
        System.out.println(
                "Revenue: " + dpResult.getTotalRevenue()
        );
        System.out.println(
                "Execution Time: "
                        + dpResult.getExecutionTime() + " ns"
        );

        System.out.println("\nGreedy Algorithm:");
        System.out.println(
                "Revenue: " + greedyResult.getTotalRevenue()
        );
        System.out.println(
                "Execution Time: "
                        + greedyResult.getExecutionTime() + " ns"
        );

        System.out.println("\nBenchmark Comparison:");

        System.out.println(
                "Revenue Gap: "
                        + (dpResult.getTotalRevenue()
                        - greedyResult.getTotalRevenue())
        );

        System.out.println("Benchmark completed.");
    }
}
