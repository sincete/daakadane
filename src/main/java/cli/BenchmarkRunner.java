package cli;

import algorithms.Kadane;
import algorithms.Kadane.Result;
import metrics.PerformanceTracker;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.Random;

/**
 * Простой CLI runner:
 * args (optional):
 *   --sizes=100,1000,10000
 *   --runs=5
 *   --distribution=random|sorted|reversed|nearly
 *   --out=target/perf.csv
 *
 * Example:
 *   mvn exec:java -Dexec.args="--sizes=100,1000,10000 --runs=3 --distribution=random --out=target/kadane.csv"
 */
public class BenchmarkRunner {
    public static void main(String[] args) throws IOException {
        String sizesArg = "100,1000,10000";
        int runs = 3;
        String distribution = "random";
        String out = "target/kadane_perf.csv";

        for (String arg : args) {
            if (arg.startsWith("--sizes=")) sizesArg = arg.substring("--sizes=".length());
            else if (arg.startsWith("--runs=")) runs = Integer.parseInt(arg.substring("--runs=".length()));
            else if (arg.startsWith("--distribution=")) distribution = arg.substring("--distribution=".length());
            else if (arg.startsWith("--out=")) out = arg.substring("--out=".length());
        }

        int[] sizes = Arrays.stream(sizesArg.split(",")).map(String::trim).mapToInt(Integer::parseInt).toArray();
        try (FileWriter fw = new FileWriter(out, false)) {
            fw.write("size,run,elapsed_ms,comparisons,array_accesses,assignments,maxSum,start,end\n");
        }

        Random rnd = new Random(42);
        for (int n : sizes) {
            for (int run = 1; run <= runs; run++) {
                int[] arr = generateArray(n, distribution, rnd);
                PerformanceTracker tracker = new PerformanceTracker();
                tracker.startTimer();
                Result r = Kadane.maxSubarray(arr, tracker);
                tracker.stopTimer();

                try (FileWriter fw = new FileWriter(out, true)) {
                    fw.write(String.format("%d,%d,%d,%d,%d,%d,%d,%d,%d%n",
                            n, run, tracker.getElapsedMillis(),
                            tracker.getComparisons(), tracker.getArrayAccesses(), tracker.getAssignments(),
                            r.maxSum, r.startIndex, r.endIndex));
                }
                System.out.println("n=" + n + " run=" + run + " -> " + r + " metrics=" + tracker);
            }
        }
        System.out.println("Results saved to " + out);
    }

    private static int[] generateArray(int n, String distribution, Random rnd) {
        int[] arr = new int[n];
        switch (distribution) {
            case "sorted":
                for (int i = 0; i < n; i++) arr[i] = i;
                break;
            case "reversed":
                for (int i = 0; i < n; i++) arr[i] = n - i;
                break;
            case "nearly":
                // mostly sorted but a few random swaps
                for (int i = 0; i < n; i++) arr[i] = i;
                for (int k = 0; k < Math.max(1, n/100); k++) {
                    int a = rnd.nextInt(n);
                    int b = rnd.nextInt(n);
                    int t = arr[a]; arr[a] = arr[b]; arr[b] = t;
                }
                break;
            case "random":
            default:
                for (int i = 0; i < n; i++) arr[i] = rnd.nextInt(201) - 100; // [-100,100]
                break;
        }
        return arr;
    }
}
