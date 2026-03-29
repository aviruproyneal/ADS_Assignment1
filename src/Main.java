import java.util.Scanner;

public class Main {

    // Task 1 Solution:
    // Time Complexity: O(n)
    // Explanation: The function makes exactly n recursive calls (from n down to 1).
    // Each call does constant time work (multiplication and addition).
    // So, total time is linear in n -> O(n).

    // Input: 'n' number of terms (Positive Integers)
    // Output: Sum of squares of first n terms

    public static int sumOfSquares(int n) {
        // Base case: If there are no terms(0), the sum is 0.
        if (n == 0) {
            return 0;
        }

        // Recursive case: n^2 + sum of squares of (n-1)
        return (n * n) + sumOfSquares(n - 1);
    }


    // Task 2 Solution:
    // Time Complexity: O(n)
    // Explanation: The function makes exactly 'n' recursive calls (from n down to 1).
    // Each call does constant time work (array access + addition).
    // So, the total time complexity is linear in n -> O(n).

    // Input: 1) An array  2) The number of first elements 'n' of array to find sum
    // Output: The sum of first 'n' elements of array.

    public static int sumFirstNElements(int[] arr, int n) {
        // Base case 1: If 'n' is 0, sum is 0.
        // If we want sum of first 0 term of array, we will get 0.
        if (n == 0) {
            return 0;
        }

        // Base case 2: If n is 1, the first element will be returned.
        if (n == 1) {
            return arr[0];
        }

        // Recursive case: Sum of first 'n' elements = last element + Sum of first (n-1) elements
        return arr[n - 1] + sumFirstNElements(arr, n - 1);
    }


    // Task 3 Solution:
    // Time Complexity: O(n)
    // Explanation: The function makes exactly 'n' recursive calls (from n down to 0).
    // Each call does constant time work (multiplication and addition).
    // So, the total time complexity is linear in n -> O(n).

    // Input: Base 'b' and Exponent 'n'.
    // Output: The sum of first 'n' power terms of base 'b'

    public static int sumOfPowers(int b, int n) {
        // Base case 1: If 'n' is 0, 1 will be returned as b^0 = 1.
        // This also deals with input case (b=0, n=0), where 0^0 will be equal to 1.
        if (n == 0) {
            return 1;
        }

        // Base case 2: If b == 0, return 1 as 0^0 = 1. Otherwise, 0^n=0.
        // This deals with input case (b=0, n=integer>0) by returning 1.
        // Input(b=0, n=integer>0): 0^0 + .... 0^n cases = 1 + 0 + 0 .... = 1
        if (b == 0) {
            return 1;
        }

        // Recursive case: Sum of powers = 1 + b * (sum of first (n-1) powers of b)
        return 1 + b * sumOfPowers(b, n - 1);
    }


    // Task 4 Solution:
    // Time Complexity: O(n)
    // Explanation: The function makes exactly 'n' recursive calls.
    // Each call does constant time work (reading input + printing after recursion).
    // So, the total time complexity is linear in n -> O(n).

    // Input: Positive integer N (Number of terms) and Scanner object (for inputting sequence terms).
    // Output: The 'n' numbers in the sequence in reverse order

    public static void readAndPrintReverse(int n, Scanner scanner) {
        // Base case: If number of sequence terms is zero, then a valid sequence won't exist.
        // So, If n is 0, stop recursion
        if (n == 0) {
            return;
        }

        // For reading the current number
        int num = scanner.nextInt();

        // For recursively reading the remaining (n-1) numbers
        readAndPrintReverse(n - 1, scanner);

        // After the recursion returns, the current number will be printed (this gives reverse order)
        System.out.print(num + " ");
    }


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Task 1 Input
        System.out.print("[Task 1] Enter 'n': ");
        int n1 = scanner.nextInt();
        System.out.println("[Task 1] The sum of the squares of the first " + n1 + " positive integers = " + sumOfSquares(n1));
        System.out.println();


        // Task 2 Input
        System.out.print("[Task 2] Enter the size of array: ");
        int size = scanner.nextInt();

        int[] arr = new int[size];
        System.out.print("[Task 2] Enter the array elements (separate by space): ");
        for (int i = 0; i < size; i++) {
            arr[i] = scanner.nextInt();
        }

        System.out.print("[Task 2] Enter number of first elements of the array to sum (n): ");
        int n2 = scanner.nextInt();

        System.out.println("[Task 2] Sum of first " + n2 + " elements = " + sumFirstNElements(arr, n2));
        System.out.println();


        // Task 3 Input
        System.out.print("[Task 3] Enter base b: ");
        int b = scanner.nextInt();

        System.out.print("[Task 3] Enter exponent n: ");
        int n3 = scanner.nextInt();

        System.out.println("[Task 3] Sum of the first " + n3 + " powers of base " + b + " = " + sumOfPowers(b, n3));
        System.out.println();


        // Task 4 Input
        System.out.print("[Task 4] Enter N (number of terms): ");
        int N = scanner.nextInt();

        System.out.print("[Task 4] Enter " + N + " terms of the sequence (separate by spaces): ");
        readAndPrintReverse(N, scanner);
        System.out.println();

        scanner.close();
    }
}