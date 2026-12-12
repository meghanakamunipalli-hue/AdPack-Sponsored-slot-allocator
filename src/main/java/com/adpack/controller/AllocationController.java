package com.adpack.controller;

import com.adpack.model.AllocationResult;
import com.adpack.model.Campaign;
import com.adpack.service.AllocationService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class AllocationController {

    private final AllocationService allocationService;

    public AllocationController(AllocationService allocationService) {
        this.allocationService = allocationService;
    }

    public record AllocationRequest(List<Campaign> campaigns, int budget, String strategy) {}

    public record ComparisonResponse(
            AllocationResult knapsack,
            AllocationResult greedy,
            double revenueGap,
            int costDifference,
            long timeDifferenceNs
    ) {}

    public record BenchmarkRow(
            int slots,
            int budget,
            double dpRevenue,
            double greedyRevenue,
            double revenueGap,
            long dpTimeNs,
            long greedyTimeNs
    ) {}

    private void validateRequest(AllocationRequest request) {
        if (request == null || request.campaigns() == null || request.campaigns().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "At least one sponsored slot is required.");
        }
        if (request.budget() < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Budget cannot be negative.");
        }
        for (Campaign c : request.campaigns()) {
            if (c.getId() == null || c.getId().isBlank()) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Every slot must have a non-empty ID.");
            }
            if (c.getCost() <= 0) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Slot cost must be greater than 0 for slot: " + c.getId());
            }
            if (c.getRevenue() < 0) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Expected revenue cannot be negative for slot: " + c.getId());
            }
        }
    }

    @PostMapping("/allocate")
    public AllocationResult allocate(@RequestBody AllocationRequest request) {
        validateRequest(request);
        return allocationService.allocate(
                request.campaigns(),
                request.budget(),
                request.strategy()
        );
    }

    @PostMapping("/compare")
    public ComparisonResponse compare(@RequestBody AllocationRequest request) {
        validateRequest(request);
        AllocationResult knapsackResult = allocationService.allocate(
                request.campaigns(), request.budget(), "KNAPSACK"
        );
        AllocationResult greedyResult = allocationService.allocate(
                request.campaigns(), request.budget(), "GREEDY"
        );

        double revenueGap = knapsackResult.getTotalRevenue() - greedyResult.getTotalRevenue();
        int costDifference = knapsackResult.getTotalCost() - greedyResult.getTotalCost();
        long timeDifferenceNs = knapsackResult.getExecutionTime() - greedyResult.getExecutionTime();

        return new ComparisonResponse(
                knapsackResult,
                greedyResult,
                revenueGap,
                costDifference,
                timeDifferenceNs
        );
    }

    @GetMapping("/benchmark")
    public List<BenchmarkRow> benchmark() {
        int[] sizes = {10, 20, 30};
        int[] budgets = {250, 600, 1200};
        List<BenchmarkRow> results = new ArrayList<>();

        for (int i = 0; i < sizes.length; i++) {
            int n = sizes[i];
            int budget = budgets[i];
            List<Campaign> sample = new ArrayList<>();
            for (int s = 1; s <= n; s++) {
                int cost = 40 + ((s * 29 + i * 17) % 160);
                double revenue = 70 + ((s * 53 + i * 37) % 280);
                sample.add(new Campaign("SLOT-" + s, cost, revenue));
            }

            AllocationResult dp = allocationService.allocate(sample, budget, "KNAPSACK");
            AllocationResult greedy = allocationService.allocate(sample, budget, "GREEDY");

            results.add(new BenchmarkRow(
                    n,
                    budget,
                    dp.getTotalRevenue(),
                    greedy.getTotalRevenue(),
                    dp.getTotalRevenue() - greedy.getTotalRevenue(),
                    dp.getExecutionTime(),
                    greedy.getExecutionTime()
            ));
        }
        return results;
    }
}