
import java.util.Random;
import java.util.Arrays;
import java.util.Locale;
import java.io.PrintWriter;
import java.io.FileWriter;
import java.io.IOException;

public class PerformanceTest {

    private static final int N = 500;

    
public static void runPerformanceTest() {

    String[] algorithms = {
        "Insertion Sort",
        "Selection Sort",
        "Quick Sort",
        "Merge Sort"
    };

    Random random = new Random();

    try (PrintWriter writer = new PrintWriter(
            new FileWriter("performance_results.csv"))) {

        writer.println("Algorithm,Size,Milliseconds,Comparisons");

        System.out.println();
        System.out.println("SORTING PERFORMANCE RESULTS");
        System.out.println("Algorithm,Size,Milliseconds,Comparisons");

        for (int multiplier = 1; multiplier <= 10; multiplier++) {

            int size = N * multiplier;

            long[] original = new long[size];

            for (int i = 0; i < size; i++) {
                original[i] = random.nextInt(200001) - 100000;
            }

            for (String algorithm : algorithms) {

                // Warm-up run
                ComparisonCounter[] warmup = createData(original);
                ComparisonCounter.resetCounter();
                sort(algorithm, warmup);

                // Actual comparison count
                ComparisonCounter[] data = createData(original);
                ComparisonCounter.resetCounter();
                sort(algorithm, data);

                long comparisons =
                    ComparisonCounter.getComparisonCount();

                // Measure average execution time
                int repetitions = 5;
                long totalTime = 0;

                for (int run = 0; run < repetitions; run++) {

                    ComparisonCounter[] testData =
                        createData(original);

                    long start = System.nanoTime();

                    sort(algorithm, testData);

                    long end = System.nanoTime();

                    totalTime += (end - start);
                }

                double milliseconds =
                    totalTime / (repetitions * 1_000_000.0);

                String result = String.format(
                    Locale.US,
                    "%s,%d,%.4f,%d",
                    algorithm,
                    size,
                    milliseconds,
                    comparisons
                );

                System.out.println(result);
                writer.println(result);
            }
        }

        System.out.println();
        System.out.println("Performance testing completed.");
        System.out.println("Results saved to performance_results.csv");

    } catch (IOException e) {

        System.out.println("Error saving results: " + e.getMessage());
    }
}


// Run the selected sorting algorithm
private static void sort(
    String algorithm, ComparisonCounter[] data) {

    switch (algorithm) {

        case "Insertion Sort":
            insertionSort(data);
            break;

        case "Selection Sort":
            selectionSort(data);
            break;

        case "Quick Sort":
            quickSort(data, 0, data.length - 1);
            break;

        case "Merge Sort":
            mergeSort(data);
            break;
    }
}


    // Create objects from the original numbers
    private static ComparisonCounter[] createData(long[] original) {

        ComparisonCounter[] data =
            new ComparisonCounter[original.length];

        for (int i = 0; i < original.length; i++) {
            data[i] = new ComparisonCounter(original[i]);
        }

        return data;
    }


    // 1. Insertion Sort
    private static void insertionSort(ComparisonCounter[] data) {

        for (int i = 1; i < data.length; i++) {

            ComparisonCounter key = data[i];
            int j = i - 1;

            while (j >= 0 && data[j].compareTo(key) > 0) {

                data[j + 1] = data[j];
                j--;
            }

            data[j + 1] = key;
        }
    }


    // 2. Selection Sort
    private static void selectionSort(ComparisonCounter[] data) {

        for (int i = 0; i < data.length - 1; i++) {

            int minIndex = i;

            for (int j = i + 1; j < data.length; j++) {

                if (data[j].compareTo(data[minIndex]) < 0) {
                    minIndex = j;
                }
            }

            ComparisonCounter temp = data[i];
            data[i] = data[minIndex];
            data[minIndex] = temp;
        }
    }


    // 3. Quick Sort
    private static void quickSort(
        ComparisonCounter[] data, int low, int high) {

        if (low < high) {

            int pivotIndex = partition(data, low, high);

            quickSort(data, low, pivotIndex - 1);
            quickSort(data, pivotIndex + 1, high);
        }
    }


    private static int partition(
        ComparisonCounter[] data, int low, int high) {

        ComparisonCounter pivot = data[high];

        int i = low - 1;

        for (int j = low; j < high; j++) {

            if (data[j].compareTo(pivot) <= 0) {

                i++;

                ComparisonCounter temp = data[i];
                data[i] = data[j];
                data[j] = temp;
            }
        }

        ComparisonCounter temp = data[i + 1];
        data[i + 1] = data[high];
        data[high] = temp;

        return i + 1;
    }


    // 4. Merge Sort
    private static void mergeSort(ComparisonCounter[] data) {

        if (data.length < 2) {
            return;
        }

        int middle = data.length / 2;

        ComparisonCounter[] left =
            Arrays.copyOfRange(data, 0, middle);

        ComparisonCounter[] right =
            Arrays.copyOfRange(data, middle, data.length);

        mergeSort(left);
        mergeSort(right);

        merge(data, left, right);
    }


    private static void merge(
        ComparisonCounter[] data,
        ComparisonCounter[] left,
        ComparisonCounter[] right) {

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < left.length && j < right.length) {

            if (left[i].compareTo(right[j]) <= 0) {
                data[k++] = left[i++];
            } else {
                data[k++] = right[j++];
            }
        }

        while (i < left.length) {
            data[k++] = left[i++];
        }

        while (j < right.length) {
            data[k++] = right[j++];
        }
    }
}
