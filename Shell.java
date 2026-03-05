public class Shell {
    
    /**
     * Sorts the array using Shell sort with pre-computed increment sequence
     * @param a the array to be sorted
     */
    public static void sort(Comparable[] a) {
        int N = a.length;
        
        // Pre-compute increment sequence: 1, 4, 13, 40, 121, 364, 1093, ...
        // Using the formula h = 3*h + 1
        int[] increments = computeIncrementSequence(N);
        
        // Sort using each increment in the sequence (largest to smallest)
        for (int idx = increments.length - 1; idx >= 0; idx--) {
            int h = increments[idx];
            
            // h-sort the array
            for (int i = h; i < N; i++) {
                // Insert a[i] among a[i-h], a[i-2*h], a[i-3*h]...
                for (int j = i; j >= h && less(a[j], a[j - h]); j -= h) {
                    exch(a, j, j - h);
                }
            }
        }
    }
    
    /**
     * Computes the increment sequence for Shell sort
     * Uses the sequence: 1, 4, 13, 40, 121, 364, 1093, ...
     * Formula: h = 3*h + 1
     * @param N the size of the array to be sorted
     * @return array of increments from smallest to largest
     */
    private static int[] computeIncrementSequence(int N) {
        // First, determine how many increments we need
        int count = 0;
        int h = 1;
        while (h < N / 3) {
            h = 3 * h + 1;
            count++;
        }
        count++; // Include the final h value
        
        // Create array and populate with increments
        int[] increments = new int[count];
        h = 1;
        for (int i = 0; i < count; i++) {
            increments[i] = h;
            h = 3 * h + 1;
        }
        
        return increments;
    }
    
    /**
     * Returns the increment sequence as a string for display
     * @param N the size of the array
     * @return string representation of the increment sequence
     */
    public static String getIncrementSequence(int N) {
        int[] increments = computeIncrementSequence(N);
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < increments.length; i++) {
            sb.append(increments[i]);
            if (i < increments.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
    
    /**
     * Compares two Comparable items
     * @param v first item
     * @param w second item
     * @return true if v < w, false otherwise
     */
    private static boolean less(Comparable v, Comparable w) {
        return v.compareTo(w) < 0;
    }
    
    /**
     * Exchanges two elements in an array
     * @param a the array
     * @param i index of first element
     * @param j index of second element
     */
    private static void exch(Comparable[] a, int i, int j) {
        Comparable t = a[i];
        a[i] = a[j];
        a[j] = t;
    }
    
    /**
     * Prints the array on a single line
     * @param a the array to print
     */
    private static void show(Comparable[] a) {
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
    }
    
    /**
     * Tests whether the array entries are in sorted order
     * @param a the array to test
     * @return true if sorted, false otherwise
     */
    public static boolean isSorted(Comparable[] a) {
        for (int i = 1; i < a.length; i++) {
            if (less(a[i], a[i - 1])) {
                return false;
            }
        }
        return true;
    }
}