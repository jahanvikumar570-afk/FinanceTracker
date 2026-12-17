package finance;

/**
 * Custom checked exception, thrown when a transaction is invalid
 * (for example a negative amount, an empty description or a duplicate ID).
 * Because it extends Exception, callers must handle it with try-catch
 * or declare it with throws.
 */
public class InvalidTransactionException extends Exception {

    public InvalidTransactionException(String message) {
        super(message);
    }
}
