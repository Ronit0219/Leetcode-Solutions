# 9. Palindrome Number

**LeetCode:** [Problem 9 – Palindrome Number](https://leetcode.com/problems/palindrome-number/)

**Difficulty:** Easy

**Topics:** Math

## Problem Summary

Given an integer `x`, determine whether it is a palindrome.

A palindrome number reads the same forward and backward.

## Examples

**Example 1:**

Input: `x = 121`

Output: `true`

Explanation: 121 reads the same forward and backward.

**Example 2:**

Input: `x = -121`

Output: `false`

Explanation: Negative numbers are not palindromes because the negative sign does not appear at the end when reversed.

**Example 3:**

Input: `x = 10`

Output: `false`

Explanation: Reversing 10 gives 01, which is not equal to 10.

## Approach

1. Store the original number in a separate variable.
2. If the number is negative, return `false`.
3. Extract the last digit using the modulo operator (`% 10`).
4. Build the reversed number by multiplying the current reverse by 10 and adding the extracted digit.
5. Remove the last digit using integer division (`/ 10`).
6. Repeat until the original number becomes zero.
7. Compare the reversed number with the original number.

If both are equal, return `true`; otherwise, return `false`.

## Complexity Analysis

- **Time Complexity:** O(log₁₀ n) – Each iteration processes one digit of the number.
- **Space Complexity:** O(1) – Only a constant amount of extra space is used.

## Solution

See [Solution.java](Solution.java).