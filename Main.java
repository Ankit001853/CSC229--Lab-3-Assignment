/*
*This algorithm finds the largest product of two elements
 * in the given array.
        *
        * Time Complexity Analysis:
        * -------------------------
        * - Outer loop (iterate1) runs from 0 to s-1
        * - Inner loop (iterate2) runs from iterate1+1 to s-1
        * - Total iterations = (s-1) + (s-2) + ... + 1 = n(n-1)/2
        * - This simplifies to O(n^2) time complexity.
        *
        * Space Complexity: O(1), because we only use a few integer variables.
        */

public class Main {
    public static void main(String[] args) {
        int[] arr = {2, 3, 4, 5};
        int size = arr.length;
        int result = NewClass.getLargest(arr, size);
        System.out.println("Largest product of two numbers: " + result);
    }
}
class NewClass {
    // Method to find the largest product of two numbers in an array
    public static int getLargest(int arr[], int s) {
        int iterate1 = 0; //First Index
        int iterate2 = 0; //Second index
        int largest = 0; //Tracks the largest product
        // Outer loop simulated with a while loop
        while (iterate1 < s - 1) {
            iterate2++; // move to the next element
            // If second index reaches the end, reset and move outer loop
            if (iterate2 == s) {
                iterate1++; // increment first index
                iterate2 = iterate1;  // reset second index
                continue; // skip product calculation for this step
            }
            // Constant time work (O(1))
            int product = arr[iterate1] * arr[iterate2]; // multiplication
            if (product > largest) { //comparison
                largest = product; //assignment
            }
        }
        return largest;
    }
}
