package finance;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Abstract base class for every financial transaction.
 * It cannot be instantiated directly; Income and Expense extend it.
 */
public abstract class Transaction implements Reportable {

    private final int transactionId;
    private final BigDecimal amount;
    private final String description;
    private final LocalDate date;

    public Transaction(int transactionId, BigDecimal amount,
                       String description, LocalDate date)
            throws InvalidTransactionException {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidTransactionException("Amount must be positive.");
        }

        if (description == null || description.isBlank()) {
            throw new InvalidTransactionException("Description cannot be empty.");
        }

        if (date == null) {
            throw new InvalidTransactionException("Date cannot be null.");
        }

        this.transactionId = transactionId;
        this.amount = amount;
        this.description = description;
        this.date = date;
    }

    public int getTransactionId() {
        return transactionId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }

    public LocalDate getDate() {
        return date;
    }

    // Each subclass says what kind of transaction it is (polymorphism)
    public abstract String getType();

    @Override
    public String toReportLine() {
        return String.format("  %s  %-8s €%10s  %s",
                date, getType(), amount, description);
    }

    @Override
    public String toString() {
        return "ID: " + transactionId + "\n"
                + "Type: " + getType() + "\n"
                + "Amount: €" + amount + "\n"
                + "Description: " + description + "\n"
                + "Date: " + date;
    }
}
