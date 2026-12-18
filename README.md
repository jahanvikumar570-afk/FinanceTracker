# Personal Finance Tracker

## 1. Project Description

The Personal Finance Tracker is a Java-based desktop application developed to help users manage their personal finances. It allows users to record income and expenses, monitor monthly budgets, calculate their remaining balance and review financial transactions.

The application uses a graphical user interface developed with **Java Swing** and CSV file handling to store transaction records.

## 2. Main Features

- Add income and expense transactions.
- Record transaction amounts, descriptions and dates.
- View transactions in a graphical table.
- Calculate total income, expenses and remaining balance.
- Set and monitor monthly budgets.
- Identify when spending exceeds the budget.
- Save and load transactions using CSV files.
- Validate user input and handle errors.

## 3. Technologies Used

| Technology | Purpose |
|---|---|
| Java 21 | Main programming language |
| Java Swing | Graphical user interface |
| IntelliJ IDEA | Development environment |
| CSV | Data storage |
| Git and GitHub | Version control |

## 4. Object-Oriented Programming Concepts

The project demonstrates important OOP principles:

- **Encapsulation:** Private fields protect transaction data.
- **Inheritance:** Income and Expense extend the abstract Transaction class.
- **Abstraction:** Transaction defines common properties and behaviour.
- **Polymorphism:** Different transaction types provide their own implementations of shared methods.

The application uses separate classes to organise transactions, budgeting, financial calculations, file storage and reporting.

## 5. Project Structure

## 5. Project Structure

```text
FinanceTracker/
│
├── Budget.java
├── DataStorage.java
├── Expense.java
├── FileStorage.java
├── FinanceGUI.java
├── FinanceManager.java
├── Income.java
├── InvalidTransactionException.java
├── Main.java
├── ReportGenerator.java
├── Reportable.java
├── Transaction.java
│
├── data/
│   └── transactions.csv
│
├── README.md
├── .gitignore
└── finance.iml
```
## 6. Requirements

- Java Development Kit (JDK) 21
- IntelliJ IDEA
- Git (for version control)

No additional GUI framework is required because Swing is included in the Java Development Kit.

## 7. How to Run

1. Clone or download the GitHub repository.
2. Open the project in IntelliJ IDEA.
3. Configure JDK 21.
4. Open the `Main.java` file.
5. Run the application.
6. Use the graphical interface to add income, expenses and manage budgets.

## 8. Data Storage

The application uses CSV file handling to save and retrieve transaction records. This allows previously saved transactions to be loaded when the application is reopened.

## 9. Testing

| Test Case | Expected Result |
|---|---|
| Add income | Income recorded |
| Add expense | Expense recorded |
| Calculate balance | Correct balance displayed |
| Set monthly budget | Budget limit applied |
| Exceed budget | Budget exceeded message |
| Restart application | Saved transactions loaded |
| Invalid amount | Validation error displayed |

## 10. Limitations and Future Improvements

Possible improvements include permanent budget storage, spending charts, additional transaction categories, improved CSV handling and more detailed monthly reports.

## 11. Author Information

- **Student Name:** Jahanvi
- **Student ID:** GH1040369
- **Course:** Advanced Programming
- **Project:** Personal Finance Tracker
- **GitHub Repository:** https://github.com/jahanvikumar570-afk/FinanceTracker.git
- **Video Link:** https://youtu.be/gbC8rdDIVSc
