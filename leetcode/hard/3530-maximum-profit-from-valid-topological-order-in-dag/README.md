# Maximum Profit from Valid Topological Order in DAG

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

You are given a **Directed Acyclic Graph (DAG)** with `n` nodes labeled from `0` to `n - 1`, represented by a 2D array `edges`, where `edges[i] = [ui, vi]` indicates a directed edge from node `ui` to `vi`. Each node has an associated **score** given in an array `score`, where `score[i]` represents the score of node `i`.

You must process the nodes in a **valid topological order**. Each node is assigned a **1-based position** in the processing order.

The **profit** is calculated by summing up the product of each node's score and its position in the ordering.

Return the **maximum** possible profit achievable with an optimal topological order.

A **topological order** of a DAG is a linear ordering of its nodes such that for every directed edge `u → v`, node `u` comes before `v` in the ordering.

 

Original
Java
 **Example 1:** 

 **Input:** n = 2, edges = [[0,1]], score = [2,3]

 **Output:** 8

 **Explanation:** 

Node 1 depends on node 0, so a valid order is `[0, 1]`.

Node	Processing Order	Score	Multiplier	Profit Calculation
0	1st	2	1	2 × 1 = 2
1	2nd	3	2	3 × 2 = 6

The maximum total profit achievable over all valid topological orders is `2 + 6 = 8`.

 **Example 2:** 

 **Input:** n = 3, edges = [[0,1],[0,2]], score = [1,6,3]

 **Output:** 25

 **Explanation:** 

Nodes 1 and 2 depend on node 0, so the most optimal valid order is `[0, 2, 1]`.

Node	Processing Order	Score	Multiplier	Profit Calculation
0	1st	1	1	1 × 1 = 1
2	2nd	3	2	3 × 2 = 6
1	3rd	6	3	6 × 3 = 18

The maximum total profit achievable over all valid topological orders is `1 + 6 + 18 = 25`.

 

 **Constraints:** 

- `1 <= n == score.length <= 22`
- `1 <= score[i] <= 105`
- `0 <= edges.length <= n * (n - 1) / 2`
- `edges[i] == [ui, vi]` denotes a directed edge from `ui` to `vi`.
- `0 <= ui, vi < n`
- `ui != vi`
- The input graph is **guaranteed** to be a **DAG**.
- There are no duplicate edges.

## Solution

**Language:** Java  
**Runtime:** 474 ms (beats 26.32%)  
**Memory:** 222.8 MB (beats 5.26%)  
**Submitted:** 2026-12-29T10:57:20.069Z  

```java
class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int size = 1 << n;

        int[] prereq = new int[n];

        // Store prerequisites for each node
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            prereq[v] |= (1 << u);
        }

        long[] dp = new long[size];

        Arrays.fill(dp, Long.MIN_VALUE);
        dp[0] = 0;

        for (int mask = 0; mask < size; mask++) {

            if (dp[mask] == Long.MIN_VALUE) {
                continue;
            }

            int position = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {

                // Skip already processed nodes
                if ((mask & (1 << i)) != 0) {
                    continue;
                }

                // Check whether all prerequisites are completed
                if ((prereq[i] & mask) == prereq[i]) {

                    int newMask = mask | (1 << i);

                    long profit = dp[mask] + (long) score[i] * position;

                    dp[newMask] = Math.max(dp[newMask], profit);
                }
            }
        }

        return (int) dp[size - 1];
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/maximum-profit-from-valid-topological-order-in-dag/)