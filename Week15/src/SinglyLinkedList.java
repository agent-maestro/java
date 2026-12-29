import java.util.NoSuchElementException;
import java.util.Objects;

public class SinglyLinkedList<T> {

    public static class Node<T> {
        private T data;
        private Node<T> next;

        Node(T data) {
            this.data = data;
            this.next = null;
        }

        public T getData() {
            return data;
        }
    }

    public Node<T> findMiddle() {
        return findMiddle(head, head);
    }

    private Node<T> findMiddle(Node<T> slow, Node<T> fast) {
        // Base case: fast reached the end (even-sized or empty list)
        // or the last node (odd-sized list)
        if (fast == null || fast.next == null) {
            return slow;
        }

        // Recursive case: advance slow by 1 node and fast by 2 nodes
        return findMiddle(slow.next, fast.next.next);
    }

    private Node<T> head;
    private Node<T> tail;
    private int size;

    public void addFirst(T value) {
        // 1. Create a new node containing value
        Node<T> newNode = new Node<>(value);

        // 2. Connect the new node's next reference to the existing head
        newNode.next = head;

        // 3. Update head to reference the new node
        head = newNode;

        // 4. If the list was empty, update tail as well
        if (size == 0) {
            tail = newNode;
        }

        // 5. Increment size
        size++;
    }

    public void addLast(T value) {
        // 1. Create a new node containing the value
        Node<T> newNode = new Node<>(value);

        // 2. If the list is empty, both head and tail should reference the new node
        if (size == 0) {
            head = newNode;
            tail = newNode;
        } else {
            // 3. Connect the existing tail's next to the new node
            tail.next = newNode;
            // 4. Update tail to reference the new node
            tail = newNode;
        }

        // 5. Increment size
        size++;
    }

    public T removeFirst() {
        // 1. Check whether the list is empty
        if (size == 0) {
            throw new NoSuchElementException("List is empty");
        }

        // 2. Store the current head's data in a temporary variable
        T removedValue = head.data;

        // 3. Move head to the next node
        head = head.next;

        // 4. Decrement size
        size--;

        // 5. If the list is now empty, set tail to null
        if (size == 0) {
            tail = null;
        }

        // 6. Return the removed value
        return removedValue;
    }

    public T removeLast() {
        // 1. Throw an exception if the list is empty
        if (size == 0) {
            throw new NoSuchElementException("List is empty");
        }

        // 2. If there's only one node, reuse removeFirst()
        if (size == 1) {
            return removeFirst();
        }

        // 3. Store the tail's data in a temporary variable
        T removedValue = tail.data;

        // 4. Create a temporary node reference starting at head
        Node<T> current = head;

        // 5. Traverse the list until you reach the second-to-last node
        while (current.next != tail) {
            current = current.next;
        }

        // 6. Make that node the new tail
        tail = current;

        // 7. Set the new tail's next reference to null
        tail.next = null;

        // 8. Decrement size
        size--;

        // 9. Return the removed value
        return removedValue;
    }

    public T get(int index) {
        // 1. Check whether the supplied index is valid
        // 2. Throw an IndexOutOfBoundsException if invalid
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }

        // 3. Create a temporary node reference starting at head
        Node<T> current = head;

        // 4. Use a for loop to advance the reference the appropriate number of times
        for (int i = 0; i < index; i++) {
            current = current.next;
        }

        // 5. Return the current node's data
        return current.data;
    }

    public int size() {
        return size;
    }

    public int sizeIterative() {
        // 1. Initialize an integer counter to zero
        int count = 0;

        // 2. Create a temporary node reference starting at head
        Node<T> current = head;

        // 3. Traverse the list using a while loop
        while (current != null) {
            // 4. Increment the counter for each node
            count++;

            // 5. Advance to the next node
            current = current.next;
        }

        // 6. Return the counter
        return count;
    }

    public int sizeRecursive() {
        return sizeRecursive(head);
    }

    private int sizeRecursive(Node<T> current) {
        // Base case: reached the end of the list (no node to count)
        if (current == null) {
            return 0;
        }

        // Recursive case: count this node (1) plus the count of the remaining nodes
        return 1 + sizeRecursive(current.next);
    }

    @Override
    public String toString() {
        // 1. Create a StringBuilder
        StringBuilder sb = new StringBuilder();

        // 2. Append the opening bracket
        sb.append("[");

        // 3. Create a temporary node reference starting at head
        Node<T> current = head;

        // 4. Traverse the list while the current node exists
        while (current != null) {
            // 5. Append each node's data
            sb.append(current.data);

            // 6. Append a comma and space only when another node follows
            if (current.next != null) {
                sb.append(", ");
            }

            // 7. Advance to the next node
            current = current.next;
        }

        // 8. Append the closing bracket
        sb.append("]");

        // 9. Return the completed string
        return sb.toString();
    }

    public boolean contains(T value) {
        return contains(head, value);
    }

    private boolean contains(Node<T> current, T value) {
        // Base case 1: reached the end of the list without finding the value
        if (current == null) {
            return false;
        }

        // Base case 2: current node's data matches the requested value
        if (Objects.equals(current.data, value)) {
            return true;
        }

        // Recursive case: continue searching the rest of the list
        return contains(current.next, value);
    }

    public void reverse() {
        // 1. Preserve the original head as the new tail
        tail = head;

        // 2 & 3. Initiate recursion at head with null previous, and assign the new head
        head = reverse(head, null);
    }

    private Node<T> reverse(Node<T> current, Node<T> previous) {
        // Base case: reached the end of the original list; previous is the new head
        if (current == null) {
            return previous;
        }

        // Save the current node's original next reference before overwriting it
        Node<T> next = current.next;

        // Reverse the current node's connection to point backward to previous
        current.next = previous;

        // Recursive case: advance to the saved next node, with current as the new previous
        return reverse(next, current);
    }
}