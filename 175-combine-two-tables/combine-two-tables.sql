# Write your MySQL query statement below
select Person.lastName,Person.firstName,Address.city,Address.state
from Person
Left Join Address
On Person.personId = Address.personId