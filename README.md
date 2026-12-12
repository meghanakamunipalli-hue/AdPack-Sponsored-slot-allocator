# AdPack — Marketplace Sponsored Slot Allocator

An end-to-end full-stack web application built with **Java, Spring Boot, and HTML/CSS/JavaScript** that solves the **0/1 Knapsack** budget allocation problem for marketplace sponsored-listing slots and compares it against a **Greedy (value-per-cost ratio)** baseline.

## Problem & Domain Framing
Given a fixed sponsored ad budget (`W`) and `n` candidate listing slots—each with a **slot cost** (bid/budget cost) and **expected revenue**—the allocator selects a subset of slots (`0/1` choice per slot) that maximizes total expected revenue without exceeding the budget.

- **Greedy Baseline:** Sorts slots in descending order of `revenue / cost` and greedily picks slots that fit within the remaining budget. Fast, but can miss optimal combinations or leave budget stranded.
- **0/1 Knapsack Dynamic Programming:** Evaluates state transitions across slots and budget capacities to guarantee the maximum-revenue combination, while reconstructing the exact selected slots.

## Architecture & Tech Stack
- **Backend:** Java, Spring Boot (`AdpackBackendApplication`, `AllocationController`, `AllocationService`, `KnapsackSolver`, `GreedySolver`)
- **Frontend:** Static web UI (`src/main/resources/static/index.html`) with sample presets, side-by-side comparison cards, and benchmark reporting
- **API Endpoints:**
  - `POST /api/allocate` — Runs a single selected strategy (`KNAPSACK` or `GREEDY`) for a given slot list and budget
  - `POST /api/compare` — Runs both `KNAPSACK` and `GREEDY` on the same input and returns revenue gap, cost difference, and runtime difference
  - `GET /api/benchmark` — Executes scaling test cases (`10`, `20`, and `30` slots across growing budgets) and reports revenues, revenue gaps, and execution times

## Complexity Summary
| Approach | Time Complexity | Space Complexity | Notes |
| :--- | :--- | :--- | :--- |
| **Greedy (Ratio)** | `O(n log n)` | `O(n)` | Dominated by sorting slots by value-per-cost ratio |
| **0/1 Knapsack DP** | `O(n · W)` | `O(n · W)` (or `O(W)` without reconstruction) | Pseudo-polynomial in budget `W`; guarantees optimal selection |

## Running Locally
1. Open the project in **IntelliJ IDEA** (or build with Maven/Gradle from the project root).
2. Run **`AdpackBackendApplication`**.
3. Open **`http://localhost:8080/index.html`** in your browser.
4. Load one of the sample presets (such as the Greedy-trap example with budget `10` and slots `A(6, 10)`, `B(5, 6)`, `C(5, 6)`), click **Compare Knapsack vs. Greedy**, or run the **10 / 20 / 30 Slot Benchmark**.