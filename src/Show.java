public class Show extends Attraction {

    public Show(String id, String name, int batchSize) {
        super(id, name, batchSize);
    }

    // Show runs whenever it has an operator, even if the queue is empty
    @Override
    public boolean canRun() {
        return getOperator() != null;
    }
}
