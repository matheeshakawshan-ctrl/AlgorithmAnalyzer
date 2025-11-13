package analyzer;

import java.util.Random;

public class LinearSearchAnalyzer {
    
    // Generate random array with fixed seed for consistency
    private int[] generateArray(int size) {
        Random rand = new Random(42);
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = rand.nextInt(1000);
        }
        return arr;
    }
    
    // Linear search algorithm
    private int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }
    
    // Measure execution time
    private double measureTime(int[] arr, int target) {
        long startTime = System.nanoTime();
        linearSearch(arr, target);
        long endTime = System.nanoTime();
        return (endTime - startTime) / 1_000_000.0; // Convert to milliseconds
    }
    
    // Main analysis method
    public void analyze() {
        System.out.println("Algorithm: Linear Search");
        System.out.println("Input Size | Time (ms)");
        System.out.println("----------------------");
        
        int[] sizes = {100, 500, 1000};
        
        for (int size : sizes) {
            int[] arr = generateArray(size);
            int target = arr[size - 1]; // Search for last element (worst case)
            
            // Run multiple times and take average for accuracy
            double totalTime = 0;
            int runs = 100;
            for (int i = 0; i < runs; i++) {
                totalTime += measureTime(arr, target);
            }
            double avgTime = totalTime / runs;
            
            System.out.printf("%-10d | %.4f\n", size, avgTime);
        }
        System.out.println();
    }
}
