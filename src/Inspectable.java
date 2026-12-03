public interface Inspectable {

    // Close the item for inspection; it cannot be used until the inspection finishes.
    void closeForInspection();

    // Reopen the item after the inspection is completed.
    void reopen();

    // Report whether the item is currently closed.
    boolean isClosed();

    // Record the outcome of the inspection.
    void recordInspectionResult(String result);

    // Return the recorded inspection result.
    String getInspectionResult();
}
