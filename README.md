# Expense tracker

A console app for recording and summarising personal expenses, written in Java to practise collections, file storage and clean class design.

**Status:** design draft, no code yet.

## Features (first version)

1. Add an expense: date, amount, category, note
2. List all expenses, newest first
3. Delete an expense by id
4. Show a month's total, broken down by category
5. Keep the data after the app closes

Out of scope for now: editing, budgets, multiple users, database, web API.

## Tech stack

| Choice | Why |
|---|---|
| Java 25 language level (runs on the installed JDK 26) | 25 is a long-term support release |
| Maven | The usual build tool alongside Spring Boot, which comes next |
| JUnit | Unit tests |
| CSV file, read and written with `java.nio.file` | Practises file I/O and parsing without a library |

No other libraries.

## Architecture (proposed)

```
Main / ConsoleMenu       reads input, prints output
        |
ExpenseService           rules: validation, totals, sorting
        |
ExpenseRepository        interface: save, find all, delete
        |
CsvExpenseRepository     reads and writes expenses.csv
```

- `Expense` is a record: `id`, `date` (`LocalDate`), `amount` (`BigDecimal`), `category`, `note`.
- Only the menu touches the console, so the service can be tested without typing input.
- The service depends on the interface, so tests can use an in-memory repository, and a database can replace the CSV later.

## Decisions

| Question | Decision |
|---|---|
| Interactive menu, or commands such as `add 250 food`? | Interactive menu |
| Fixed categories (`enum`) or free text? | `enum`: readable, and a mistyped category in code fails at compile time. A new category needs a code change |
| What happens to commas and quotes in a note? | Open, decide at milestone 4 |

## Milestones

Each one fits in a 40-minute build block.

- [ ] 1. Maven project that builds, runs and passes one test
- [ ] 2. `Expense` record and `Category`, with validation tests
- [ ] 3. In-memory repository and service: add, list, delete
- [ ] 4. CSV repository: save and load, including a missing file
- [ ] 5. Console menu, including bad input
- [ ] 6. Monthly summary by category
- [ ] 7. Finish the README and push
