package com.adpack;

import com.adpack.model.AllocationResult;
import com.adpack.model.Campaign;
import com.adpack.service.AllocationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AdpackAllocationTests {

    private AllocationService allocationService;

    @BeforeEach
    void setUp() {
        allocationService = new AllocationService();
    }

    @Test
    void example1_optimalSelectionMatchesExpected() {
        List<Campaign> slots = List.of(
                new Campaign("P", 2, 3),
                new Campaign("Q", 3, 4),
                new Campaign("R", 4, 5)
        );

        AllocationResult dp = allocationService.allocate(slots, 5, "KNAPSACK");
        assertNotNull(dp);
        assertEquals(7.0, dp.getTotalRevenue(), 0.001);
        assertEquals(5, dp.getTotalCost());
    }

    @Test
    void example2_knapsackBeatsGreedyOnGreedyTrap() {
        List<Campaign> slots = List.of(
                new Campaign("A", 6, 10),
                new Campaign("B", 5, 6),
                new Campaign("C", 5, 6)
        );

        AllocationResult dp = allocationService.allocate(slots, 10, "KNAPSACK");
        AllocationResult greedy = allocationService.allocate(slots, 10, "GREEDY");

        assertNotNull(dp);
        assertNotNull(greedy);
        assertEquals(12.0, dp.getTotalRevenue(), 0.001);
        assertEquals(10.0, greedy.getTotalRevenue(), 0.001);
        assertTrue(dp.getTotalRevenue() > greedy.getTotalRevenue());
    }

    @Test
    void exercise_knapsackFindsOptimalPair() {
        List<Campaign> slots = List.of(
                new Campaign("M", 3, 5),
                new Campaign("N", 4, 6),
                new Campaign("O", 5, 8)
        );

        AllocationResult dp = allocationService.allocate(slots, 8, "KNAPSACK");
        assertNotNull(dp);
        assertEquals(13.0, dp.getTotalRevenue(), 0.001);
        assertEquals(8, dp.getTotalCost());
    }

    @Test
    void zeroBudget_returnsZeroRevenue() {
        List<Campaign> slots = List.of(new Campaign("A", 5, 10));

        AllocationResult dp = allocationService.allocate(slots, 0, "KNAPSACK");
        assertNotNull(dp);
        assertEquals(0.0, dp.getTotalRevenue(), 0.001);
        assertEquals(0, dp.getTotalCost());
    }
}