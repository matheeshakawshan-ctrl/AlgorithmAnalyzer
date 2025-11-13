package analyzer;

import java.util.Random;

public class BubbleSortAnalyzer {
    
    // Generate random array
    private int[] generateArray(int size) {
        Random rand = new Random(42);
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = rand.nextInt(1000);
        }
        return arr;
    }
    
    // Bubble sort algorithm
    private void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Swap elements
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
    
    // Measure execution time
    private double measureTime(int[] arr) {
        long startTime = System.nanoTime();
        bubbleSort(arr);
        long endTime = System.nanoTime();
        return (endTime - startTime) / 1_000_000.0;
    }
    
    // Main analysis method
    public void analyze() {
        System.out.println("Algorithm: Bubble Sort");
        System.out.println("Input Size | Time (ms)");
        System.out.println("----------------------");
        
        int[] sizes = {100, 500, 1000};
        
        for (int size : sizes) {
            double totalTime = 0;
            int runs = 10; // Fewer runs because sorting is slower
            
            for (int i = 0; i < runs; i++) {
                int[] arr = generateArray(size);
                totalTime += measureTime(arr);
            }
            double avgTime = totalTime / runs;
            
            System.out.printf("%-10d | %.4f\n", size, avgTime);
        }
        System.out.println();
    }
}