# Transfer approval by an advisor

As a compliance officer at Banque,
I want a transfer that takes a customer's daily total above €10,000 to wait for an advisor's approval,
so that unusual movements are caught before the money leaves.

## Rules

- The approval-free threshold is €10,000 per customer per day.
- The daily total counts the transfers already executed today plus the new transfer.
- A daily total equal to the threshold goes through without approval.
- Above the threshold, the transfer waits for an advisor's approval instead of being executed.

## Examples from the trio discussion

| Already transferred today | New transfer | Expected result |
| --- | --- | --- |
| €0 | €9,000 | executed |
| €9,000 | €1,000 | executed |
| €9,000 | €9,000 | pending approval |
