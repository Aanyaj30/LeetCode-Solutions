-- ========================================================
-- 181. Employees Earning More Than Their Managers
-- Difficulty : Easy
-- Language   : MySQL
-- Solution   : #1
-- Runtime    : 335 ms (Beats 79%)
-- Memory     : 0B (Beats 100%)
-- Link       : https://leetcode.com/problems/employees-earning-more-than-their-managers/
-- ========================================================

# Write your MySQL query statement below
SELECT e.name as Employee
FROM Employee e
JOIN Employee m
ON e.managerID = m.id
WHERE e.salary > m.salary;

