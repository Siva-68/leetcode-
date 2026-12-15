# 1992. Find All Groups of Farmland

**LeetCode:** [Find All Groups of Farmland](https://leetcode.com/problems/find-all-groups-of-farmland/)  
**Difficulty:** Medium  
**Topic:** Matrix, Depth-First Search (DFS)

## Problem

You are given an `m x n` binary matrix named `land`:

- `1` represents a cell containing farmland.
- `0` represents a forest cell.

Farmland groups are rectangular and do not overlap. Return the coordinates of each group's top-left and bottom-right corners in the format:

`[r1, c1, r2, c2]`

where `(r1, c1)` is the top-left corner and `(r2, c2)` is the bottom-right corner.

## Approach: Depth-First Search (DFS)

I use a nested loop to scan the matrix. Whenever I find a cell containing `1`, it is the top-left unvisited cell of a farmland group.

1. Initialize the group's boundaries as `[row, col, row, col]`.
2. Start DFS from that cell.
3. During DFS, mark each visited farmland cell as `0` so it is not processed again.
4. Update the bottom-right row and column whenever a cell is visited.
5. Explore the cell below and the cell to the right.
6. After the DFS finishes, add the group's boundary coordinates to the result.

Because each farmland group is guaranteed to be rectangular and groups do not overlap, exploring down and right from its top-left cell visits the entire group.

## Java Solution

See [1992-Find-All-Groups-of-Farmland.java](./1992-Find-All-Groups-of-Farmland.java).

## Complexity Analysis

Let `m` be the number of rows and `n` be the number of columns.

- **Time Complexity:** `O(m × n)` — every cell is visited at most once.
- **Auxiliary Space Complexity:** Up to `O(m × n)` for the recursive DFS call stack in the worst case.
- **Result Space:** `O(k)`, where `k` is the number of farmland groups.

## Important Note

The solution modifies the input matrix by changing visited farmland cells from `1` to `0`. This is used to keep track of visited cells and avoid processing the same group more than once.
