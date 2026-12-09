
import java.util.Scanner;
import java.util.Scanner;
import java.util.Random;
import java.util.Arrays;

public class Main {


public static int[] generateRandomNumbers() {

    Random random = new Random();

    int[] numbers = new int[10];

    for (int i = 0; i < numbers.length; i++) {

        numbers[i] = random.nextInt(201) - 100;
    }

    return numbers;
}


    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        boolean running = true;

        while (running) {

            System.out.println("\nMenu of Searching and Sorting Testbed.");
            System.out.println();
            System.out.println("1)  Linear searching");
            System.out.println("2)  Binary searching");
            System.out.println("3)  O(n^2) type of sorting");
            System.out.println("4)  O(n*log(n)) type of sorting");
            System.out.println("5)  Sorting performance");
            System.out.println();
            System.out.println("q/Q) Quit");
            System.out.println();

            System.out.print("Your choice: ");

            String choice = scanner.nextLine().trim();

            
switch (choice) {

    case "1":
        System.out.print(
            "In the list are values 0, ..., 9; " +
            "which value would you like to search with linear search? "
        );

        int linearTarget = Integer.parseInt(scanner.nextLine());

        int[] linearNumbers = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};

        if (SearchAlgorithms.linearSearch(linearNumbers, linearTarget)) {
            System.out.println("Found");
        } else {
            System.out.println("Not found");
        }
        break;


    case "2":
        System.out.print(
            "In the list are values 0, ..., 9; " +
            "which value would you like to search with binary search? "
        );

        int binaryTarget = Integer.parseInt(scanner.nextLine());

        int[] binaryNumbers = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};

        if (SearchAlgorithms.binarySearch(binaryNumbers, binaryTarget)) {
            System.out.println("Found");
        } else {
            System.out.println("Not found");
        }
        break;


    
case "3":

    int[] insertionData = generateRandomNumbers();

    System.out.println("Data set before insertion sorting:");
    System.out.println(Arrays.toString(insertionData));

    SortingAlgorithms.insertionSort(insertionData);

    System.out.println("Data set after insertion sorting:");
    System.out.println(Arrays.toString(insertionData));

    break;


case "4":

    int[] quickData = generateRandomNumbers();

    System.out.println("Data set before quicksort:");
    System.out.println(Arrays.toString(quickData));

    SortingAlgorithms.quickSort(
        quickData, 0, quickData.length - 1
    );

    System.out.println("Data set after quicksort:");
    System.out.println(Arrays.toString(quickData));

    break;


    
case "5":

    PerformanceTest.runPerformanceTest();

    break;


    case "q":
    case "Q":
        running = false;
        System.out.println("Application closed.");
        break;

    default:
        System.out.println("Invalid choice. Try again.");
        }

        }

        scanner.close();
    }
}
