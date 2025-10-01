package algorithms;

import metrics.PerformanceTracker;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class KadaneTest {

    @Test
    public void testSingleElement() {
        int[] a = {5};
        var res = Kadane.maxSubarray(a, new PerformanceTracker());
        Assertions.assertEquals(5, res.maxSum);
        Assertions.assertEquals(0, res.startIndex);
        Assertions.assertEquals(0, res.endIndex);
    }

    @Test
    public void testAllNegative() {
        int[] a = {-5, -2, -7, -3};
        var res = Kadane.maxSubarray(a, new PerformanceTracker());
        Assertions.assertEquals(-2, res.maxSum);
        Assertions.assertEquals(1, res.startIndex);
        Assertions.assertEquals(1, res.endIndex);
    }

    @Test
    public void testMixed() {
        int[] a = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        var res = Kadane.maxSubarray(a, new PerformanceTracker());
        Assertions.assertEquals(6, res.maxSum);
        Assertions.assertEquals(3, res.startIndex);
        Assertions.assertEquals(6, res.endIndex);
    }

    @Test
    public void testEmptyThrows() {
        int[] a = {};
        Assertions.assertThrows(IllegalArgumentException.class, () -> Kadane.maxSubarray(a, new PerformanceTracker()));
    }
}
