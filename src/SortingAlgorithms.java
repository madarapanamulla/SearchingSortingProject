
public class SortingAlgorithms {

    // 1. Insertion Sort - O(n^2)
    public static void insertionSort(int[] numbers) {

        for (int i = 1; i < numbers.length; i++) {

            int key = numbers[i];
            int j = i - 1;

            while (j >= 0 && numbers[j] > key) {
                numbers[j + 1] = numbers[j];
                j--;
            }

            numbers[j + 1] = key;
        }
    }


    // 2. Selection Sort - O(n^2)
    public static void selectionSort(int[] numbers) {

        for (int i = 0; i < numbers.length - 1; i++) {

            int minIndex = i;

            for (int j = i + 1; j < numbers.length; j++) {

                if (numbers[j] < numbers[minIndex]) {
                    minIndex = j;
                }
            }

            int temp = numbers[i];
            numbers[i] = numbers[minIndex];
            numbers[minIndex] = temp;
        }
    }


    // 3. Quick Sort - O(n log n) average
    public static void quickSort(int[] numbers, int low, int high) {

        if (low < high) {

            int pivotIndex = partition(numbers, low, high);

            quickSort(numbers, low, pivotIndex - 1);
            quickSort(numbers, pivotIndex + 1, high);
        }
    }

    private static int partition(int[] numbers, int low, int high) {

        int pivot = numbers[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {

            if (numbers[j] <= pivot) {

                i++;

                int temp = numbers[i];
                numbers[i] = numbers[j];
                numbers[j] = temp;
            }
        }

        int temp = numbers[i + 1];
        numbers[i + 1] = numbers[high];
        numbers[high] = temp;

        return i + 1;
    }


    // 4. Merge Sort - O(n log n)
    public static void mergeSort(int[] numbers) {

        if (numbers.length < 2) {
            return;
        }

        int middle = numbers.length / 2;

        int[] left = new int[middle];
        int[] right = new int[numbers.length - middle];

        for (int i = 0; i < middle; i++) {
            left[i] = numbers[i];
        }

        for (int i = middle; i < numbers.length; i++) {
            right[i - middle] = numbers[i];
        }

        mergeSort(left);
        mergeSort(right);

        merge(numbers, left, right);
    }


    private static void merge(int[] numbers, int[] left, int[] right) {

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < left.length && j < right.length) {

            if (left[i] <= right[j]) {
                numbers[k] = left[i];
                i++;
            } else {
                numbers[k] = right[j];
                j++;
            }

            k++;
        }

        while (i < left.length) {
            numbers[k] = left[i];
            i++;
            k++;
        }

        while (j < right.length) {
            numbers[k] = right[j];
            j++;
            k++;
        }
    }
}
