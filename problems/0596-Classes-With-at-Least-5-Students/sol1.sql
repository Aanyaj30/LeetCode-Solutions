-- ========================================================
-- 596. Classes With at Least 5 Students
-- Difficulty : Easy
-- Language   : MySQL
-- Solution   : #1
-- Runtime    : 259 ms (Beats 98%)
-- Memory     : 0B (Beats 100%)
-- Link       : https://leetcode.com/problems/classes-with-at-least-5-students/
-- ========================================================

# Write your MySQL query statement below
SELECT class
FROM Courses
GROUP BY class
HAVING count(student) >= 5;