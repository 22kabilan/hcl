# Day 21 Assignment: Constraints, Composite Index, View & Cascading Deletes

This archive contains the updated e-commerce SQL schema (with integrity constraints and cascading deletes), test scripts, and verified execution outputs.

## Archive Contents

* **`README.md`**: Documentation of the archive contents and how to run the scripts.
* **`schema_and_seed.sql`**: DDL with `NOT NULL`, `UNIQUE`, `CHECK`, `FOREIGN KEY`, and `ON DELETE CASCADE` constraints, plus the sample dataset.
* **`day21_tests_and_views.sql`**: SQL script containing constraint rejection tests, `EXPLAIN QUERY PLAN` comparisons before/after creating the composite index, the `vw_category_sales_summary` reporting view, and the cascading delete test.
* **`output.txt`**: Actual terminal/execution output proving each constraint rejects invalid data, index plan improvement, view query results, and cascade delete verification.

## How to Run Locally (SQLite CLI)

```bash
sqlite3 ecommerce_day21.db < schema_and_seed.sql
sqlite3 -header -column ecommerce_day21.db < day21_tests_and_views.sql
```
*(Note: `PRAGMA foreign_keys = ON;` is included at the top of the scripts to enforce foreign keys and cascading deletes in SQLite.)*
