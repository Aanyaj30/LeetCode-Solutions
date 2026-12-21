-- ========================================================
-- 175. Combine Two Tables
-- Difficulty : Easy
-- Language   : MySQL
-- Solution   : #1
-- Runtime    : 387 ms (Beats 63%)
-- Memory     : 0B (Beats 100%)
-- Link       : https://leetcode.com/problems/combine-two-tables/
-- ========================================================

# Write your MySQL query statement below
SELECT firstName, lastName, city, state 
FROM Person
LEFT JOIN Address
ON Person.personId = Address.personId;