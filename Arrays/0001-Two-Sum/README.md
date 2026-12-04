
# 1. Two Sum

**LeetCode:** [Problem 1 – Two Sum](https://leetcode.com/problems/two-sum/)

**Difficulty:** Easy

**Topics:** Array, HashMap

## Problem Summary

Given an array of integers and a target value, find the indices of two distinct elements whose sum equals the target.

## Example

**Input:**
nums = [2, 7, 11, 15], target = 9

**Output:**
[0, 1]

**Explanation:**
nums[0] + nums[1] = 2 + 7 = 9.

## Approach

1. Create a HashMap to store array elements and their indices.
2. Traverse the array.
3. Calculate the complement (target - current element).
4. Check whether the complement exists in the HashMap.
5. If found, return the stored index and current index.
6. Otherwise, store the current element and its index.

## Complexity Analysis

- **Time Complexity:** O(n) – Single traversal of the array.
- **Space Complexity:** O(n) – HashMap stores elements and indices.

## Solution

See [Solution.java](Solution.java).
