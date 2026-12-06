# 7. Reverse Integer

**LeetCode:** [Problem 7 – Reverse Integer](https://leetcode.com/problems/reverse-integer/)

**Difficulty:** Medium

**Topics:** Math

## Problem Summary

Given a signed 32-bit integer `x`, reverse its digits and return the reversed integer.

If reversing the integer causes it to go outside the signed 32-bit integer range, return `0`.

## Examples

**Example 1:**

Input: `x = 123`

Output: `321`

**Example 2:**

Input: `x = -123`

Output: `-321`

**Example 3:**

Input: `x = 120`

Output: `21`

## Approach

1. Initialize `rev` to store the reversed number and `rem` to store the extracted digit.
2. Use a while loop until the original number becomes zero.
3. Extract the last digit using the modulo operator (`% 10`).
4. Before updating the reversed number, check whether it is approaching the integer overflow limit using `Integer.MAX_VALUE / 10` and `Integer.MIN_VALUE / 10`.
5. If the overflow condition is met, return `0`.
6. Otherwise, multiply `rev` by 10 and add the extracted digit.
7. Remove the last digit from the original number using integer division (`/ 10`).
8. Return the reversed number.

## Complexity Analysis

- **Time Complexity:** O(log₁₀ |x|) – Each iteration processes one digit of the integer.
- **Space Complexity:** O(1) – Only a constant amount of extra space is used.

## Solution

See [Solution.java](Solution.java).