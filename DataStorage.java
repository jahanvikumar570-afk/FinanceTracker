package finance;

import java.io.IOException;

/**
 * Contract for saving and loading transactions.
 * FileStorage implements it with a CSV file; a database class
 * could implement the same interface later without changing Main or the GUI.
 */
public interface DataStorage {

    void save(FinanceManager manager) throws IOException;

    void load(FinanceManager manager) throws IOException;
}
