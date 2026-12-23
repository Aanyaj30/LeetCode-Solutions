-- ========================================================
-- 586. Customer Placing the Largest Number of Orders
-- Difficulty : Easy
-- Language   : MySQL
-- Solution   : #1
-- Runtime    : 598 ms (Beats 30%)
-- Memory     : 0B (Beats 100%)
-- Link       : https://leetcode.com/problems/customer-placing-the-largest-number-of-orders/
-- ========================================================

# Write your MySQL query statement below
SELECT customer_number 
FROM Orders
GROUP BY customer_number
ORDER BY COUNT(order_number) DESC
LIMIT 1;