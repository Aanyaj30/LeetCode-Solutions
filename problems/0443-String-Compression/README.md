<div align="center">

# 443. String Compression

![Difficulty](https://img.shields.io/badge/DIFFICULTY-Medium-ffa116?style=for-the-badge&labelColor=1a1a2e)  ![Language](https://img.shields.io/badge/LANGUAGE-Java-6c5ce7?style=for-the-badge&labelColor=1a1a2e)  ![Solutions](https://img.shields.io/badge/SOLUTIONS-1-6c5ce7?style=for-the-badge&labelColor=1a1a2e)  ![Date](https://img.shields.io/badge/DATE-2026--12--03-605d5d?style=for-the-badge&labelColor=1a1a2e)

[![View on LeetCode](https://img.shields.io/badge/View%20on-LeetCode-ffa116?style=flat-square&logo=leetcode&logoColor=ffa116)](https://leetcode.com/problems/string-compression/)

</div>

---

<div align="center">

<picture>
  <source media="(prefers-color-scheme: dark)" srcset="panel-dark.svg">
  <source media="(prefers-color-scheme: light)" srcset="panel-light.svg">
  <img alt="Topics: Two Pointers, String — best runtime 1 ms (Beats 100%), best memory 45 MB (Beats 60%)" src="panel-dark.svg">
</picture>

</div>

> **New personal best** — Runtime improved on this submission.

### HOW IT WENT

| | |
|:--|:--|
| **Attempts** | first try |
| **Time to solve** | 87 h 44 min |
| **Verdicts** | ✅ Accepted |

---

### NOTES

_No notes yet._

---

### SOLUTIONS (1)

| # | File | Language | Date |
|:-:|------|:--------:|:----:|
| 1 | [sol1.java](./sol1.java) | `Java` | 2026-12-03 ← **latest** |

---

### PROBLEM DESCRIPTION

Given an array of characters `chars`, compress it using the following algorithm:

Begin with an empty string `s`. For each group of **consecutive repeating characters** in `chars`:

	- If the group's length is `1`, append the character to `s`.

	- Otherwise, append the character followed by the group's length.

The compressed string `s` **should not be returned separately**, but instead, be stored **in the input character array `chars`**. Note that group lengths that are `10` or longer will be split into multiple characters in `chars`.

After you are done **modifying the input array,** return *the new length of the array*.

You must write an algorithm that uses only constant extra space.

**Note: **The characters in the array beyond the returned length do not matter and should be ignored.

 

**Example 1:**

```

**Input:** chars = ["a","a","b","b","c","c","c"]
**Output:** 6
**Explanation:** The groups are `"aa"`, `"bb"`, and `"ccc"`. This compresses to `"a2b2c3"`.
After modifying the input array in-place, the first 6 characters of `chars` should be `["a","2","b","2","c","3"]`.

```

**Example 2:**

```

**Input:** chars = ["a"]
**Output:** 1
**Explanation:** The only group is `"a"`, which remains uncompressed since it is a single character.
After modifying the input array in-place, the first character of `chars` should be `["a"]`.

```

**Example 3:**

```

**Input:** chars = ["a","b","b","b","b","b","b","b","b","b","b","b","b"]
**Output:** 4
**Explanation:** The groups are `"a"` and `"bbbbbbbbbbbb"`. This compresses to `"ab12"`.
After modifying the input array in-place, the first 4 characters of `chars` should be `["a","b","1","2"]`.

```

 

**Constraints:**

	- `1 <= chars.length <= 2000`

	- `chars[i]` is a lowercase English letter, uppercase English letter, digit, or symbol.

---

<div align="center">

<sub>Auto-synced by <strong>LeetSync</strong> · Built by <a href="https://deveshsamant.in/">Devesh Samant</a></sub>

</div>
