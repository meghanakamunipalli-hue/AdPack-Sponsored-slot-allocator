package com.adpack.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Campaign {
    private final String id;
    private final int cost;
    private final double revenue;

    @JsonCreator
    public Campaign(
            @JsonProperty("id") String id,
            @JsonProperty("cost") int cost,
            @JsonProperty("revenue") double revenue) {
        this.id = id;
        this.cost = cost;
        this.revenue = revenue;
    }

    public String getId() {
        return id;
    }

    public int getCost() {
        return cost;
    }

    public double getRevenue() {
        return revenue;
    }

    public double getRevenuePerCost() {
        return cost == 0 ? 0.0 : revenue / cost;
    }

    @Override
    public String toString() {
        return "Campaign ID: " + id + " | Cost: " + cost + " | Revenue: " + revenue;
    }
}