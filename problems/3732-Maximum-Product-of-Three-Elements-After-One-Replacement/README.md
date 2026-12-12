<div align="center">

# 3732. Maximum Product of Three Elements After One Replacement

![Difficulty](https://img.shields.io/badge/DIFFICULTY-Medium-ffa116?style=for-the-badge&labelColor=1a1a2e)  ![Language](https://img.shields.io/badge/LANGUAGE-Java-6c5ce7?style=for-the-badge&labelColor=1a1a2e)  ![Solutions](https://img.shields.io/badge/SOLUTIONS-1-6c5ce7?style=for-the-badge&labelColor=1a1a2e)  ![Date](https://img.shields.io/badge/DATE-2026--12--12-605d5d?style=for-the-badge&labelColor=1a1a2e)

[![View on LeetCode](https://img.shields.io/badge/View%20on-LeetCode-ffa116?style=flat-square&logo=leetcode&logoColor=ffa116)](https://leetcode.com/problems/maximum-product-of-three-elements-after-one-replacement/)

</div>

---

<div align="center">

<picture>
  <source media="(prefers-color-scheme: dark)" srcset="panel-dark.svg">
  <source media="(prefers-color-scheme: light)" srcset="panel-light.svg">
  <img alt="Topics: Array, Math, Greedy, Sorting — best runtime 5 ms (Beats 95%), best memory 96.8 MB (Beats 38%)" src="panel-dark.svg">
</picture>

</div>

> **New personal best** — Runtime improved on this submission.

### HOW IT WENT

| | |
|:--|:--|
| **Attempts** | first try |
| **Time to solve** | 1 min |
| **Verdicts** | ✅ Accepted |

---

### NOTES

_No notes yet._

---

### SOLUTIONS (1)

| # | File | Language | Date |
|:-:|------|:--------:|:----:|
| 1 | [sol1.java](./sol1.java) | `Java` | 2026-12-12 ← **latest** |

---

### PROBLEM DESCRIPTION

You are given an integer array `nums`.

You **must** replace **exactly one** element in the array with **any** integer value in the range `[-10^5, 10^5]` (inclusive).

After performing this single replacement, determine the **maximum possible product** of **any three** elements at **distinct indices** from the modified array.

Return an integer denoting the **maximum product** achievable.

 

**Example 1:**

**Input:** nums = [-5,7,0]

**Output:** 3500000

**Explanation:**

Replacing 0 with -10^5 gives the array `[-5, 7, -10^5]`, which has a product `(-5) * 7 * (-10^5) = 3500000`. The maximum product is 3500000.

**Example 2:**

**Input:** nums = [-4,-2,-1,-3]

**Output:** 1200000

**Explanation:**

Two ways to achieve the maximum product include:

	- `[-4, -2, -3]` &rarr; replace -2 with 10^5 &rarr; product = `(-4) * 10^5 * (-3) = 1200000`.

	- `[-4, -1, -3]` &rarr; replace -1 with 10^5 &rarr; product = `(-4) * 10^5 * (-3) = 1200000`.

The maximum product is 1200000.

**Example 3:**

**Input:** nums = [0,10,0]

**Output:** 0

**Explanation:**

There is no way to replace an element with another integer and not have a 0 in the array. Hence, the product of all three elements will always be 0, and the maximum product is 0.

 

**Constraints:**

	- `3 <= nums.length <= 10^5`

	- `-10^5 <= nums[i] <= 10^5`

---

<div align="center">

<sub>Auto-synced by <strong>LeetSync</strong> · Built by <a href="https://deveshsamant.in/">Devesh Samant</a></sub>

</div>
