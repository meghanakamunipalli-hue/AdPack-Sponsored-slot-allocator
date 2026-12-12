
package com.adpack.model;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AllocationResult {

    private final List<Campaign> selectedCampaigns;
    private final double totalRevenue;
    private final int totalCost;
    private final long executionTime;

    public AllocationResult(List<Campaign> selectedCampaigns,
                            double totalRevenue,
                            int totalCost,
                            long executionTime) {

        this.selectedCampaigns =
                Collections.unmodifiableList(selectedCampaigns);

        this.totalRevenue = totalRevenue;
        this.totalCost = totalCost;
        this.executionTime = executionTime;
    }

    public List<Campaign> getSelectedCampaigns() {
        return selectedCampaigns;
    }

    public double getTotalRevenue() {
        return totalRevenue;
    }

    public int getTotalCost() {
        return totalCost;
    }

    public long getExecutionTime() {
        return executionTime;
    }
}
