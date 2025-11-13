package analyzer;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== CIT300 Algorithm Performance Analyzer ===\n");
        
        QuickSortAnalyzer quickSort = new QuickSortAnalyzer();
        quickSort.analyze();
        
        LinearSearchAnalyzer linearSearch = new LinearSearchAnalyzer();
        linearSearch.analyze();
        
        BinarySearchAnalyzer binarySearch = new BinarySearchAnalyzer();
        binarySearch.analyze();
      
        BubbleSortAnalyzer bubbleSort = new BubbleSortAnalyzer();
        bubbleSort.analyze();
    }
}
