AdPack — Marketplace Sponsored Slot Allocator

An end-to-end full-stack web application developed using Java, Spring Boot, and HTML/CSS/JavaScript to optimize the allocation of marketplace sponsored-listing slots using the 0/1 Knapsack algorithm and compare its performance with a Greedy (value-per-cost ratio) approach.

Problem & Domain Framing

Given a fixed sponsored advertising budget ("W") and "n" candidate listing slots, each having a slot cost and expected revenue, the allocator selects the best combination of slots to maximize expected revenue without exceeding the available budget.

- Greedy Baseline: Sorts slots in descending order of their revenue-to-cost ratio and selects slots that fit within the remaining budget. It is efficient but may not always produce the optimal result.
- 0/1 Knapsack Dynamic Programming: Uses dynamic programming to evaluate different slot combinations and identify the maximum possible revenue while respecting the budget constraint.

Architecture & Tech Stack

- Backend: Java and Spring Boot ("AdpackBackendApplication", "AllocationController", "AllocationService", "KnapsackSolver", "GreedySolver").
- Frontend: HTML, CSS, and JavaScript-based web interface ("src/main/resources/static/index.html") with sample inputs, algorithm comparison, and benchmark results.
- API Endpoints:
  - "POST /api/allocate" — Executes the selected allocation strategy ("KNAPSACK" or "GREEDY").
  - "POST /api/compare" — Compares both algorithms using revenue, cost, and execution-time differences.
  - "GET /api/benchmark" — Tests algorithm performance with different input sizes (10, 20, and 30 slots).

Complexity Summary

Approach| Time Complexity| Space Complexity| Notes
Greedy (Ratio)| "O(n log n)"| "O(n)"| Sorting based on revenue-to-cost ratio.
0/1 Knapsack DP| "O(n · W)"| "O(n · W)"| Guarantees optimal selection with reconstruction.

Running Locally

1. Open the project in IntelliJ IDEA or use Maven/Gradle from the project directory.
2. Run "AdpackBackendApplication".
3. Open "https://adpack-sponsored-slot-allocator-1.onrender.com/" in your browser.
4. Load a sample preset and try the Compare Knapsack vs. Greedy feature.
5. Run the benchmark using the 10, 20, or 30-slot test cases to compare algorithm performance.

Project Highlights

- Budget-constrained sponsored slot allocation.
- Comparison of Greedy and Dynamic Programming approaches.
- Revenue optimization and budget utilization.
- Algorithm performance benchmarking.
- Interactive web-based interface.
