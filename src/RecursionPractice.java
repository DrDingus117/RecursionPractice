public class RecursionPractice {

    // 1. Factorial method
    public static int factorial(int n) {
        // Base case: if n is 0, factorial is 1
        if (n == 0) {
            return 1;
        }

        // Recursive case: multiply n by factorial of (n - 1)
        // This moves toward the base case by decreasing n each time
        return n * factorial(n - 1);
    }

    // 2. Sum of array method
    public static int sumArray(int[] arr, int index) {
        // Base case: if index reaches the end of the array
        if (index >= arr.length) {
            return 0;
        }

        // Recursive case: add current element to the sum of the rest
        // Moves toward the base case by increasing the index
        return arr[index] + sumArray(arr, index + 1);
    }

    // 3. Fibonacci method
    public static int fibonacci(int n) {
        // Base cases: fibonacci(0) = 0, fibonacci(1) = 1
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }

        // Recursive case: sum of previous two Fibonacci numbers
        // Moves toward the base case by reducing n
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    // Main method to test everything
    public static void main(String[] args) {

        // Test factorial
        System.out.println("Factorial of 5: " + factorial(5));

        // Test sumArray
        int[] numbers = {2, 4, 6, 8};
        System.out.println("Sum of array: " + sumArray(numbers, 0));

        // Test fibonacci
        System.out.println("Fibonacci of 7: " + fibonacci(7));
    }
}