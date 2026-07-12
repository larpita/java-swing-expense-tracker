# Java Swing Expense Tracker

A desktop expense tracking application built using Java Swing. The application allows users to add, search, delete, filter, and summarize expenses while storing data persistently in CSV files.

## Application Preview

![Expense Tracker Application](screenshots/img.png)
## Features

- Add expenses with amount, category, and description
- Automatically assign a unique expense ID
- Automatically record the expense date
- View expenses in a JTable
- Search expenses by category
- Filter expenses by date
- Delete selected expenses
- View category-wise expense totals
- View grand total of all expenses
- Export date-filtered expenses to CSV
- Persist expense data between application restarts

## Technologies Used

- Java 17
- Java Swing
- Maven
- Apache Commons CSV
- Java Collections Framework
    - ArrayList
    - HashMap
- Java File Handling

## Project Structure

```text
src/com/expensetracker/
├── model/
│   └── Expense.java
├── service/
│   └── ExpenseService.java
├── file/
│   └── ExpenseFileManager.java
├── ui/
│   └── ExpenseTrackerGUI.java
└── main/
    └── Main.java
```

## Architecture

The project follows a simple layered design:

- **Model** - Represents expense data
- **Service** - Handles expense operations and business logic
- **File Manager** - Handles CSV persistence and export
- **UI** - Handles the Swing graphical interface
- **Main** - Application entry point

## How to Run

1. Clone the repository.

```bash
git clone https://github.com/larpita/java-swing-expense-tracker.git
```

2. Open the project in IntelliJ IDEA.

3. Load the Maven dependencies.

4. Run:

```text
src/com/expensetracker/main/Main.java
```

## CSV Persistence

Expenses are stored locally in `expenses.csv`.

The application automatically loads saved expenses when it starts and preserves expense IDs and dates.

Apache Commons CSV is used to safely handle CSV values, including descriptions containing commas.

## What I Learned

Through this project, I worked with:

- Object-Oriented Programming
- Encapsulation
- Layered application design
- Java Collections
- Swing event handling
- Exception handling
- File persistence
- CSV parsing
- Maven dependency management
- Git and GitHub