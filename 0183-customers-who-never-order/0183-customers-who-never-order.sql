# Write your MySQL query statement below
SELECT Customers.name AS Customers
From Customers
LEFT JOIN Orders
ON Customers.id=Orders.CustomerId
WHERE Orders.CustomerId is NULL;