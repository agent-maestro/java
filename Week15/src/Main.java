import java.util.NoSuchElementException;

public class Main {
    public static void main(String[] args) {
        // ==========================================
        // PART 1A: SinglyLinkedList Tests
        // ==========================================
        System.out.println("=== SinglyLinkedList Tests ===");
        SinglyLinkedList<Integer> list = new SinglyLinkedList<>();

        System.out.println("1. Empty list: " + list);
        list.addFirst(20);
        System.out.println("2. After addFirst(20): " + list);
        list.addFirst(10);
        System.out.println("3. After addFirst(10): " + list);
        list.addLast(30);
        System.out.println("4. After addLast(30): " + list);
        list.addLast(40);
        System.out.println("5. After addLast(40): " + list);
        System.out.println("6. Element at index 2: " + list.get(2));
        System.out.println("7. Size: " + list.size() + " | Size (iterative): " + list.sizeIterative());
        System.out.println("8. Removed first: " + list.removeFirst());
        System.out.println("9. Removed last: " + list.removeLast());
        System.out.println("10. Remaining list: " + list);
        System.out.println("11. Size: " + list.size() + " | Size (iterative): " + list.sizeIterative());
        list.removeFirst();
        list.removeLast();
        System.out.println("12. After removing remaining nodes: " + list);
        System.out.println("13. Final size: " + list.size() + " | Size (iterative): " + list.sizeIterative());

        System.out.println("\n--- SinglyLinkedList Exception Testing ---");
        try {
            list.get(5);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Caught expected exception for get(5): " + e.getMessage());
        }
        try {
            list.removeFirst();
        } catch (NoSuchElementException e) {
            System.out.println("Caught expected exception for removeFirst(): " + e.getMessage());
        }
        try {
            list.removeLast();
        } catch (NoSuchElementException e) {
            System.out.println("Caught expected exception for removeLast(): " + e.getMessage());
        }

        // ==========================================
        // PART 1B: DoublyLinkedList Tests
        // ==========================================
        System.out.println("\n=== DoublyLinkedList Tests ===");
        DoublyLinkedList<Integer> doubleList = new DoublyLinkedList<>();

        // 1. Print empty list
        System.out.println("1. Empty list: " + doubleList);

        // 2. addFirst(20)
        doubleList.addFirst(20);
        System.out.println("2. After addFirst(20): " + doubleList);

        // 3. addFirst(10)
        doubleList.addFirst(10);
        System.out.println("3. After addFirst(10): " + doubleList);

        // 4. addLast(40)
        doubleList.addLast(40);
        System.out.println("4. After addLast(40): " + doubleList);

        // 5. addAt(2, 30)
        doubleList.addAt(2, 30);
        System.out.println("5. After addAt(2, 30): " + doubleList);

        // 6. addAt(0, 5)
        doubleList.addAt(0, 5);
        System.out.println("6. After addAt(0, 5): " + doubleList);

        // 7. addAt(5, 50)
        doubleList.addAt(5, 50);
        System.out.println("7. After addAt(5, 50): " + doubleList);

        // 8. printBackward()
        System.out.print("8. Backward: ");
        doubleList.printBackward();

        // 9. get(1)
        System.out.println("9. get(1): " + doubleList.get(1));

        // 10. get(4)
        System.out.println("10. get(4): " + doubleList.get(4));

        // 11. size()
        System.out.println("11. size(): " + doubleList.size());

        // 12. removeAt(2)
        System.out.println("12. removeAt(2): " + doubleList.removeAt(2));

        // 13. removeFirst()
        System.out.println("13. removeFirst(): " + doubleList.removeFirst());

        // 14. removeLast()
        System.out.println("14. removeLast(): " + doubleList.removeLast());

        // 15. Print remaining list
        System.out.println("15. Remaining list: " + doubleList);

        // 16. printBackward()
        System.out.print("16. Backward: ");
        doubleList.printBackward();

        // 17. size()
        System.out.println("17. size(): " + doubleList.size());

        // Bonus exception testing
        System.out.println("\n--- DoublyLinkedList Exception Testing ---");

        try {
            doubleList.get(-1);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Caught expected exception for get(-1): " + e.getMessage());
        }

        try {
            doubleList.addAt(10, 100);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Caught expected exception for addAt(10, 100): " + e.getMessage());
        }

        try {
            doubleList.removeAt(3); // size is currently 3
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Caught expected exception for removeAt(3): " + e.getMessage());
        }

        // Clear the remaining 3 nodes to test removing from an empty list
        while (doubleList.size() > 0) {
            doubleList.removeFirst();
        }

        try {
            doubleList.removeFirst();
        } catch (NoSuchElementException e) {
            System.out.println("Caught expected exception for removeFirst() on empty list: " + e.getMessage());
        }

        try {
            doubleList.removeLast();
        } catch (NoSuchElementException e) {
            System.out.println("Caught expected exception for removeLast() on empty list: " + e.getMessage());
        }

        // ==========================================
        // PART 2: Recursive Linked List Tests
        // ==========================================
        System.out.println("\n=== Recursive Linked List Tests ===");

        SinglyLinkedList<Integer> recursiveList = new SinglyLinkedList<>();

        // 1. sizeRecursive() on empty list
        System.out.println("1. sizeRecursive() (empty): " + recursiveList.sizeRecursive());

        // 2. contains(10) on empty list
        System.out.println("2. contains(10) (empty): " + recursiveList.contains(10));

        // 3. findMiddle() on empty list (avoid calling .getData() on null)
        System.out.println("3. findMiddle() (empty): " + recursiveList.findMiddle());

        // 4. Reverse empty list
        recursiveList.reverse();
        System.out.println("4. Reverse empty list: " + recursiveList);

        // 5. Add 10, 20, 30, 40, 50 using addLast()
        recursiveList.addLast(10);
        recursiveList.addLast(20);
        recursiveList.addLast(30);
        recursiveList.addLast(40);
        recursiveList.addLast(50);
        System.out.println("5. Populated list: " + recursiveList);

        // 6. sizeRecursive()
        System.out.println("6. sizeRecursive(): " + recursiveList.sizeRecursive());

        // 7. contains(30)
        System.out.println("7. contains(30): " + recursiveList.contains(30));

        // 8. contains(99)
        System.out.println("8. contains(99): " + recursiveList.contains(99));

        // 9. findMiddle().getData()
        System.out.println("9. findMiddle(): " + recursiveList.findMiddle().getData());

        // 10. Reverse list
        recursiveList.reverse();
        System.out.println("10. After reverse(): " + recursiveList);

        // 11. sizeRecursive()
        System.out.println("11. sizeRecursive(): " + recursiveList.sizeRecursive());

        // 12. Reverse again
        recursiveList.reverse();
        System.out.println("12. After second reverse(): " + recursiveList);

        // 13. Append 60
        recursiveList.addLast(60);
        System.out.println("13. After addLast(60): " + recursiveList);

        // 14. findMiddle().getData()
        System.out.println("14. findMiddle() (even size): " + recursiveList.findMiddle().getData());

        // 15. Reverse list
        recursiveList.reverse();
        System.out.println("15. After reverse(): " + recursiveList);

        // 16. Append 70 (verifies tail was updated during reversal)
        recursiveList.addLast(70);
        System.out.println("16. After addLast(70): " + recursiveList);

        // 17. sizeRecursive()
        System.out.println("17. Final sizeRecursive(): " + recursiveList.sizeRecursive());

        // ==========================================
        // PART 2B: Fibonacci & Memoization Tests
        // ==========================================
        System.out.println("\n=== Fibonacci Tests ===");

        int[] fibInputs = {0, 1, 5, 10, 20, 30};

        System.out.printf("%-8s %-15s %-15s%n", "Input", "Standard", "Memoized");
        for (int n : fibInputs) {
            long standard = Recursion.fibonacci(n);
            long memoized = Recursion.fibonacciMemoized(n);
            System.out.printf("%-8d %-15d %-15d%n", n, standard, memoized);
        }

        // Skip standard recursion for n = 50 due to O(2^n) runtime
        System.out.println("fibonacciMemoized(50): " + Recursion.fibonacciMemoized(50));

        // ==========================================
        // PART 2C: Tower of Hanoi Tests
        // ==========================================
        System.out.println("\n=== Tower of Hanoi Tests ===");

        System.out.println("--- 0 Disks (Expected: no moves) ---");
        Recursion.towerOfHanoi(0, 'A', 'B', 'C');

        System.out.println("\n--- 1 Disk (Expected: 1 move) ---");
        Recursion.towerOfHanoi(1, 'A', 'B', 'C');

        System.out.println("\n--- 3 Disks (Expected: 7 moves) ---");
        Recursion.towerOfHanoi(3, 'A', 'B', 'C');

        System.out.println("\n--- -1 Disks (Expected: caught exception) ---");
        try {
            Recursion.towerOfHanoi(-1, 'A', 'B', 'C');
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected exception for -1 disks: " + e.getMessage());
        }
    }
}