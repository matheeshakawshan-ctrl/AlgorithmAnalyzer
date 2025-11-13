package analyzer;

import java.util.Arrays;
import java.util.Random;

public class BinarySearchAnalyzer {
    
    // Generate sorted random array (binary search requires sorted data)
    private int[] generateArray(int size) {
        Random rand = new Random(42);
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = rand.nextInt(1000);
        }
        Arrays.sort(arr); // Sort the array for binary search
        return arr;
    }
    
    // Binary search algorithm
    private int binarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;
        
        while (left <= right) {
            int mid = left + (right - left) / 2;
            
            if (arr[mid] == target) {
                return mid;
            }
            if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }
    
    // Measure execution time
    private double measureTime(int[] arr, int target) {
        long startTime = System.nanoTime();
        binarySearch(arr, target);
        long endTime = System.nanoTime();
        return (endTime - startTime) / 1_000_000.0;
    }
    
    // Main analysis method
    public void analyze() {
        System.out.println("Algorithm: Binary Search");
        System.out.println("Input Size | Time (ms)");
        System.out.println("----------------------");
        
        int[] sizes = {100, 500, 1000};
        
        for (int size : sizes) {
            int[] arr = generateArray(size);
            int target = arr[size - 1]; // Search for last element
            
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


