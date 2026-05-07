# Technical Assignment — Bug Resolution & Code Maintenance

## Overview
This repository contains solutions for the Java Developer Support Role technical assignment focused on:

- Bug fixing
- Code maintenance
- Concurrency handling
- Resource management
- Exception handling

Java Version: 8+

---

# Tasks Completed

## Task 1 — LoanAccountService.getOverdueLoans()
Fixed:
- NullPointerException caused by uninitialized list
- Null dueDate handling
- Safe handling for null accounts list

---

## Task 2 — ConcurrentModificationException Analysis
Provided analysis for:
- Root cause of ConcurrentModificationException
- Most likely problematic code pattern
- Minimal safe fix using Iterator.remove()

---

## Task 3 — BankStatementBatchProcessor
Fixed:
- Race condition on processedCount
- Thread-safety issue in multi-threaded environment

---

## Task 4 — ReportDAO
Fixed:
- Database connection leak
- PreparedStatement leak
- ResultSet leak

Implemented:
- try-with-resources

---

## Task 5 — DocumentValidator
Fixed:
- Excessive stack trace logging
- Returning null from exception block
- Possible NullPointerException
- Swallowed exceptions

Implemented:
- SLF4J logging
- Proper validation handling

---

# Project Structure

```text
src/
├── Task1.java
├── Task2analysis
├── Task3.java
├── Task4.java
├── Task5.java
