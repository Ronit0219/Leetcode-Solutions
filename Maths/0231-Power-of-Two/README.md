# 231. Power of Two

**LeetCode:** [Problem 231 – Power of Two](https://leetcode.com/problems/power-of-two/)

**Difficulty:** Easy

**Topics:** Math, Bit Manipulation

## Problem Summary

Given an integer `n`, determine whether it is a power of two.

A number is a power of two if it can be expressed as \(2^k\), where `k` is a non-negative integer.

## Examples

**Example 1:**

Input: `n = 1`

Output: `true`

Explanation: \(2^0 = 1\).

**Example 2:**

Input: `n = 16`

Output: `true`

Explanation: \(2^4 = 16\).

**Example 3:**

Input: `n = 3`

Output: `false`

## Approach

1. Check whether `n` is less than or equal to zero. If so, return `false`.
2. Repeatedly divide `n` by 2 while it is divisible by 2.
3. After the loop, check whether the remaining value is equal to 1.
4. If it is 1, the number is a power of two; otherwise, it is not.

## Complexity Analysis

- **Time Complexity:** O(log n) – The number is repeatedly divided by 2.
- **Space Complexity:** O(1) – No additional data structures are used.

## Solution

See [Solution.java](Solution.java).