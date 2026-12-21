-- ========================================================
-- 584. Find Customer Referee
-- Difficulty : Easy
-- Language   : MySQL
-- Solution   : #1
-- Runtime    : 645 ms (Beats 24%)
-- Memory     : 0B (Beats 100%)
-- Link       : https://leetcode.com/problems/find-customer-referee/
-- ========================================================

# Write your MySQL query statement below
SELECT name FROM Customer
WHERE referee_id != 2 
OR referee_id IS NULL;