package metrics;

import java.io.FileWriter;
import java.io.IOException;
import java.time.Instant;

public class PerformanceTracker {
    private long comparisons = 0;
    private long arrayAccesses = 0;
    private long assignments = 0;
    private long startTimeNs = 0;
    private long endTimeNs = 0;

    public void startTimer() { startTimeNs = System.nanoTime(); }
    public void stopTimer() { endTimeNs = System.nanoTime(); }

    public void incrementComparisons() { comparisons++; }
    public void incrementArrayAccesses() { arrayAccesses++; }
    public void incrementArrayAccesses(long n) { arrayAccesses += Math.max(0, n); }
    public void incrementAssignments() { assignments++; }
    public void incrementAssignments(long n) { assignments += Math.max(0, n); }

    public long getComparisons() { return comparisons; }
    public long getArrayAccesses() { return arrayAccesses; }
    public long getAssignments() { return assignments; }
    public long getElapsedMillis() {
        if (startTimeNs == 0) return 0;
        long end = (endTimeNs == 0) ? System.nanoTime() : endTimeNs;
        return (end - startTimeNs) / 1_000_000;
    }

    public String toCsvLine(String label, int n) {
        return String.format("%s,%d,%d,%d,%d,%d%n",
                Instant.now().toString(), n, getElapsedMillis(), comparisons, arrayAccesses, assignments);
    }

    public void appendCsv(String filePath, String label, int n) throws IOException {
        try (FileWriter fw = new FileWriter(filePath, true)) {
            fw.write("timestamp,n,elapsed_ms,comparisons,array_accesses,assignments\n");
            fw.write(toCsvLine(label, n));
        }
    }

    @Override
    public String toString() {
        return "PerformanceTracker{" +
                "comparisons=" + comparisons +
                ", arrayAccesses=" + arrayAccesses +
                ", assignments=" + assignments +
                ", elapsedMs=" + getElapsedMillis() +
                '}';
    }
}
