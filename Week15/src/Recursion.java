public class Recursion {

    /**
     * Calculates the nth Fibonacci number using standard recursion.
     *
     * Time Complexity: O(2^n) — exponential. Each call branches into two
     * additional recursive calls, causing the same subproblems (such as
     * fibonacci(2) or fibonacci(3)) to be recalculated repeatedly as n grows.
     */
    public static long fibonacci(int n) {
        // Reject negative inputs
        if (n < 0) {
            throw new IllegalArgumentException("Input must be non-negative: " + n);
        }

        // Base case 1: F(0) = 0
        if (n == 0) {
            return 0;
        }

        // Base case 2: F(1) = 1
        if (n == 1) {
            return 1;
        }

        // Recursive case: F(n) = F(n - 1) + F(n - 2)
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    /**
     * Calculates the nth Fibonacci number using top-down recursion with memoization.
     *
     * Complexity Comparison:
     * - Standard Recursion: O(2^n) time, O(n) call stack space.
     * - Memoized Recursion: O(n) time, O(n) space (call stack + memo array).
     *   Each Fibonacci value from 0 to n is computed at most once and cached.
     */
    public static long fibonacciMemoized(int n) {
        // 1. Reject negative inputs
        if (n < 0) {
            throw new IllegalArgumentException("Input must be non-negative: " + n);
        }

        // 2. Create a long array of length n + 1 (initialized to 0 by Java)
        long[] memo = new long[n + 1];

        // 3. Pass the input and shared cache array into the private helper
        return fibonacciMemoized(n, memo);
    }

    private static long fibonacciMemoized(int n, long[] memo) {
        // Base case 1: F(0) = 0
        if (n == 0) {
            return 0;
        }

        // Base case 2: F(1) = 1
        if (n == 1) {
            return 1;
        }

        // Cache hit: return the previously computed result immediately
        if (memo[n] != 0) {
            return memo[n];
        }

        // Recursive case: compute, store in the cache, and return the result
        memo[n] = fibonacciMemoized(n - 1, memo) + fibonacciMemoized(n - 2, memo);
        return memo[n];
    }

    /**
     * Solves the Tower of Hanoi puzzle recursively.
     *
     * Time Complexity: O(2^n) — requires (2^n - 1) total moves.
     * Space Complexity: O(n) — maximum call stack depth is n.
     */
    public static void towerOfHanoi(int n, char source,
                                    char auxiliary, char destination) {
        // 1. Reject negative disk counts
        if (n < 0) {
            throw new IllegalArgumentException("Number of disks cannot be negative: " + n);
        }

        // 2. Base case: no disks left to move
        if (n == 0) {
            return;
        }

        // 3. Recursive case (Part 1): move top n - 1 disks from source to auxiliary,
        //    using destination as the temporary peg
        towerOfHanoi(n - 1, source, destination, auxiliary);

        // 4. Move the largest remaining disk (disk n) directly from source to destination
        System.out.println("Move disk " + n + " from " + source + " to " + destination);

        // 5. Recursive case (Part 2): move the n - 1 disks from auxiliary to destination,
        //    using source as the temporary peg
        towerOfHanoi(n - 1, auxiliary, source, destination);
    }
}