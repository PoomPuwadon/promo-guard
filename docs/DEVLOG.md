# Devlog

## 7 dec 2026

did a design session, studied the problem and explored the fixes

**The Problem:**
- for example, flash sale, 2 people request at the same time, running condition (i think that's what its called) occurs, one request checks before the previous one writes, even though the budget is just exceeded, both can still write

**Storing Money:**
- need to store money without decimals, adding up 0.1 and 0.2 for example can create a weird number that isn't equal to exactly 0.3 

**Idempotentcy key and one-per-user limit:**
- idempotency key is a unique key of a request, and one user can only get a confirmation status once

**The Fixes:**

the bad version : just check and write every request that comes in

- fix 1: synchronized on Java, this one only allows one request to access a code at once, but when there are more than one server copy, two or more requests can be use up the budget at the same time, so exceeding limits is stil possible
- fix 2: pessimistic lock, locks a row, when one request tries to write on that row it has to wait for the current request on that row to finish, works but really slow because of the wait
- fix 3: optimistic lock, don't really get it
- fix 4: atomic UPDATE, let the database both check and write in one statement
- fix 5: redis (probably not exploring within the 3-day challenge window)

**PLANS FOR NEXT SESSIONS:** 
*campaign API -> bad version -> test to prove overspending -> the 4 fixes make that test pass -> Idempotency key*


## 8 dec 2026

was busy, so just experimented with fix no. 1 on a mock memory-based data on Java to test the idea (didn't go so well)

## 9 dec 2026 #1

**Spring Boot, Docker and PostgreSQL initialization**
- initialized spring boot project template
- got postgres running in docker
- learned about images / containers / yaml basics / little bit of debugging 
- got AI to write up CI testscontainers


## 9 dec 2026 #2

- flyway runs the sql files, can only run each one once, updating SHOULD always be adding a new file
- learned a little bit of SQL for the first time and wrote the V1 file
- not really enough time to tackle everything, so picked the bad fix, atomic fix, and most of campaign classes to hand write
- results show bad fix gave out 4x the budget as the atomic fix