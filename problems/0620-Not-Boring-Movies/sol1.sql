-- ========================================================
-- 620. Not Boring Movies
-- Difficulty : Easy
-- Language   : MySQL
-- Solution   : #1
-- Runtime    : 246 ms (Beats 76%)
-- Memory     : 0B (Beats 100%)
-- Link       : https://leetcode.com/problems/not-boring-movies/
-- ========================================================

# Write your MySQL query statement below
SELECT * FROM Cinema
WHERE (Cinema.id%2 != 0) && (Cinema.description != "boring")
ORDER BY rating DESC;