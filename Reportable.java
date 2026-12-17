package finance;

/**
 * Interface for any object that can describe itself as one line of a report.
 * It is implemented by unrelated classes (Transaction and Budget),
 * which is the typical use of an interface: a shared capability,
 * not a shared family.
 */
public interface Reportable {

    String toReportLine();
}
