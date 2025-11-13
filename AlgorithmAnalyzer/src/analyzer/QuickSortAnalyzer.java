package analyzer;

import java.util.Random;

public class QuickSortAnalyzer {
    
    // Generate random array
    private int[] generateArray(int size) {
        Random rand = new Random(42);
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = rand.nextInt(1000);
        }
        return arr;
    }
    
    // Quick sort algorithm
    private void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }
    
    // Partition method for quick sort
    private int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;
        
        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                // Swap arr[i] and arr[j]
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        
        // Swap arr[i+1] and arr[high] (pivot)
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        
        return i + 1;
    }
    
    // Measure execution time
    private double measureTime(int[] arr) {
        long startTime = System.nanoTime();
        quickSort(arr, 0, arr.length - 1);
        long endTime = System.nanoTime();
        return (endTime - startTime) / 1_000_000.0;
    }
    
    // Main analysis method
    public void analyze() {
        System.out.println("Algorithm: Quick Sort");
        System.out.println("Input Size | Time (ms)");
        System.out.println("----------------------");
        
        int[] sizes = {100, 500, 1000};
        
        for (int size : sizes) {
            double totalTime = 0;
            int runs = 10;
            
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
