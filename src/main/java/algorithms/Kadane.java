package algorithms;

import metrics.PerformanceTracker;
import java.util.Objects;

public class Kadane {

    public static class Result {
        public final long maxSum;
        public final int startIndex;
        public final int endIndex; // inclusive

        public Result(long maxSum, int startIndex, int endIndex) {
            this.maxSum = maxSum;
            this.startIndex = startIndex;
            this.endIndex = endIndex;
        }

        @Override
        public String toString() {
            return "Result{maxSum=" + maxSum + ", start=" + startIndex + ", end=" + endIndex + "}";
        }
    }


    public static Result maxSubarray(int[] arr, PerformanceTracker tracker) {
        Objects.requireNonNull(arr, "Input array must not be null");
        if (arr.length == 0) {
            throw new IllegalArgumentException("Array must contain at least one element");
        }
        if (tracker != null) tracker.startTimer();

        long maxSoFar = arr[0];
        long maxEndingHere = arr[0];
        int start = 0, end = 0, s = 0;
        if (tracker != null) {
            tracker.incrementArrayAccesses(2); // reading arr[0] twice conceptually
            tracker.incrementAssignments(4); // for initial assignments
        }

        for (int i = 1; i < arr.length; i++) {
            if (tracker != null) tracker.incrementArrayAccesses(); // reading arr[i]
            // decide whether to start new subarray at i or extend
            tracker.incrementComparisons();
            if (maxEndingHere + arr[i] < arr[i]) {
                maxEndingHere = arr[i];
                s = i;
                if (tracker != null) tracker.incrementAssignments(2);
            } else {
                maxEndingHere = maxEndingHere + arr[i];
                if (tracker != null) {
                    tracker.incrementAssignments();
                    tracker.incrementArrayAccesses(); // reading maxEndingHere in expression
                }
            }

            tracker.incrementComparisons();
            if (maxEndingHere > maxSoFar) {
                maxSoFar = maxEndingHere;
                start = s;
                end = i;
                if (tracker != null) tracker.incrementAssignments(3);
            }
        }
        if (tracker != null) tracker.stopTimer();
        return new Result(maxSoFar, start, end);
    }
}
