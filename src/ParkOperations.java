import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ParkOperations {

    // Shared counter that several threads may update at the same time
    private static class VisitorCounter {
        private int total = 0;

        // synchronized: only one thread at a time may change the total
        public synchronized void add(int amount) {
            total += amount;
        }

        public synchronized int getTotal() {
            return total;
        }
    }

    private final VisitorCounter counter = new VisitorCounter();

    // Run every attraction at the same time, then wait for all of them to finish
    public void runParkConcurrently(Park park, int cyclesPerAttraction) {
        List<Attraction> all = park.getAllAttractions();
        VisitorCounter shared = counter;
        ExecutorService pool = Executors.newFixedThreadPool(Math.max(1, all.size()));

        for (Attraction a : all) {
            // One task per attraction: it runs its own cycles
            pool.submit(() -> {
                int servedByThisAttraction = 0;
                for (int i = 0; i < cyclesPerAttraction; i++) {
                    servedByThisAttraction += a.runCycle();
                }
                shared.add(servedByThisAttraction);
                System.out.println(a.getName() + " finished on "
                        + Thread.currentThread().getName()
                        + "; park total so far = " + shared.getTotal());
            });
        }

        // No new tasks may be accepted, then wait for the running ones
        pool.shutdown();
        try {
            if (!pool.awaitTermination(10, TimeUnit.SECONDS)) {
                System.out.println("Some cycles did not finish within the time limit");
            }
        } catch (InterruptedException e) {
            System.out.println("Interrupted while waiting: " + e.getMessage());
            Thread.currentThread().interrupt();
        }
        System.out.println("All attractions finished.");
    }

    // Park-wide total of visitors served during the concurrent run
    public int getTotalServed() {
        return counter.getTotal();
    }
}
