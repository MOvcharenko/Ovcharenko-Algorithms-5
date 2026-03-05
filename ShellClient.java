/**
 * Shell Sort Test Client
 * @author Maksym Ovcharenko
 * Course: SDT 202 Design and Analysis of Data Structures and Algorithms
 * Due Date: March 17
 * Time Spent: ~2 hours
 * Description: Client program to test the Shell sort implementation with
 * pre-computed increment sequences. Tests various data types and sizes.
 * AI Tools: No AI code generation tools were used
 */

import java.util.Random;

public class ShellClient {
    
    /**
     * Main method to test Shell sort
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   SHELL SORT TEST CLIENT");
        System.out.println("========================================");
        System.out.println();
        
        // Test 1: Small integer array
        testSmallIntegerArray();
        
        // Test 2: String array
        testStringArray();
        
        // Test 3: Already sorted array
        testSortedArray();
        
        // Test 4: Reverse sorted array
        testReverseSortedArray();
        
        // Test 5: Array with duplicates
        testDuplicates();
        
        // Test 6: Large random array
        testLargeArray();
        
        // Test 7: Different array sizes showing increment sequences
        testIncrementSequences();
        
        // Test 8: Performance comparison
        testPerformance();
        
        System.out.println("\n========================================");
        System.out.println("   ALL TESTS COMPLETED SUCCESSFULLY");
        System.out.println("========================================");
    }
    
    /**
     * Test 1: Small integer array
     */
    private static void testSmallIntegerArray() {
        System.out.println("Test 1: Small Integer Array");
        System.out.println("----------------------------");
        
        Integer[] a = {5, 2, 8, 1, 9, 3, 7, 4, 6};
        
        System.out.print("Before: ");
        printArray(a);
        
        System.out.println("Increment sequence: " + Shell.getIncrementSequence(a.length));
        
        Shell.sort(a);
        
        System.out.print("After:  ");
        printArray(a);
        
        System.out.println("Sorted: " + Shell.isSorted(a));
        System.out.println();
    }
    
    /**
     * Test 2: String array
     */
    private static void testStringArray() {
        System.out.println("Test 2: String Array");
        System.out.println("----------------------------");
        
        String[] a = {"shell", "sort", "example", "algorithm", "data", 
                      "structure", "increment", "sequence"};
        
        System.out.print("Before: ");
        printArray(a);
        
        Shell.sort(a);
        
        System.out.print("After:  ");
        printArray(a);
        
        System.out.println("Sorted: " + Shell.isSorted(a));
        System.out.println();
    }
    
    /**
     * Test 3: Already sorted array
     */
    private static void testSortedArray() {
        System.out.println("Test 3: Already Sorted Array");
        System.out.println("----------------------------");
        
        Integer[] a = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        
        System.out.print("Before: ");
        printArray(a);
        
        Shell.sort(a);
        
        System.out.print("After:  ");
        printArray(a);
        
        System.out.println("Sorted: " + Shell.isSorted(a));
        System.out.println();
    }
    
    /**
     * Test 4: Reverse sorted array
     */
    private static void testReverseSortedArray() {
        System.out.println("Test 4: Reverse Sorted Array");
        System.out.println("----------------------------");
        
        Integer[] a = {10, 9, 8, 7, 6, 5, 4, 3, 2, 1};
        
        System.out.print("Before: ");
        printArray(a);
        
        Shell.sort(a);
        
        System.out.print("After:  ");
        printArray(a);
        
        System.out.println("Sorted: " + Shell.isSorted(a));
        System.out.println();
    }
    
    /**
     * Test 5: Array with duplicates
     */
    private static void testDuplicates() {
        System.out.println("Test 5: Array with Duplicates");
        System.out.println("----------------------------");
        
        Integer[] a = {5, 2, 8, 2, 9, 5, 7, 8, 2, 5};
        
        System.out.print("Before: ");
        printArray(a);
        
        Shell.sort(a);
        
        System.out.print("After:  ");
        printArray(a);
        
        System.out.println("Sorted: " + Shell.isSorted(a));
        System.out.println();
    }
    
    /**
     * Test 6: Large random array
     */
    private static void testLargeArray() {
        System.out.println("Test 6: Large Random Array");
        System.out.println("----------------------------");
        
        int size = 100;
        Integer[] a = generateRandomArray(size, 1000);
        
        System.out.println("Array size: " + size);
        System.out.println("Increment sequence: " + Shell.getIncrementSequence(size));
        System.out.print("First 10 before: ");
        for (int i = 0; i < 10; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println("...");
        
        Shell.sort(a);
        
        System.out.print("First 10 after:  ");
        for (int i = 0; i < 10; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println("...");
        
        System.out.println("Sorted: " + Shell.isSorted(a));
        System.out.println();
    }
    
    /**
     * Test 7: Different array sizes showing increment sequences
     */
    private static void testIncrementSequences() {
        System.out.println("Test 7: Increment Sequences for Different Sizes");
        System.out.println("-----------------------------------------------");
        
        int[] sizes = {10, 50, 100, 500, 1000, 5000};
        
        for (int size : sizes) {
            System.out.println("N = " + String.format("%5d", size) + 
                             ": " + Shell.getIncrementSequence(size));
        }
        System.out.println();
    }
    
    /**
     * Test 8: Performance comparison
     */
    private static void testPerformance() {
        System.out.println("Test 8: Performance Test");
        System.out.println("----------------------------");
        
        int[] sizes = {1000, 5000, 10000};
        
        System.out.printf("%-10s %-20s %-15s%n", "Size", "Time (ms)", "Sorted?");
        System.out.println("-----------------------------------------------");
        
        for (int size : sizes) {
            Integer[] a = generateRandomArray(size, 100000);
            
            long startTime = System.currentTimeMillis();
            Shell.sort(a);
            long endTime = System.currentTimeMillis();
            
            long duration = endTime - startTime;
            boolean sorted = Shell.isSorted(a);
            
            System.out.printf("%-10d %-20d %-15s%n", size, duration, sorted);
        }
        System.out.println();
    }
    
    /**
     * Generates a random array of integers
     * @param size the size of the array
     * @param maxValue the maximum value (exclusive)
     * @return array of random integers
     */
    private static Integer[] generateRandomArray(int size, int maxValue) {
        Integer[] a = new Integer[size];
        Random rand = new Random();
        for (int i = 0; i < size; i++) {
            a[i] = rand.nextInt(maxValue);
        }
        return a;
    }
    
    /**
     * Prints an array on a single line
     * @param a the array to print
     */
    private static void printArray(Comparable[] a) {
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
    }
}