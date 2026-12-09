
public class ComparisonCounter implements Comparable<ComparisonCounter> {

    private long value;

    private static long comparisonCount = 0;

    public ComparisonCounter(long value) {
        this.value = value;
    }

    public long getValue() {
        return value;
    }

    @Override
    public int compareTo(ComparisonCounter other) {

        comparisonCount++;

        return Long.compare(this.value, other.value);
    }

    public static void resetCounter() {
        comparisonCount = 0;
    }

    public static long getComparisonCount() {
        return comparisonCount;
    }
}
