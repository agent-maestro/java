import java.util.NoSuchElementException;

public class DoublyLinkedList<T> {

    private static class Node<T> {
        T data;
        Node<T> next;
        Node<T> prev;

        Node(T data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    private Node<T> head;
    private Node<T> tail;
    private int size;

    public DoublyLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    public void addFirst(T value) {
        // 1. Create a new node containing value
        Node<T> newNode = new Node<>(value);

        // 2. Set the new node's next reference to the existing head
        newNode.next = head;

        // 3. If the list is empty, update tail to reference the new node
        if (size == 0) {
            tail = newNode;
        } else {
            // 4. Otherwise, update the existing head's prev reference to the new node
            head.prev = newNode;
        }

        // 5. Update head to reference the new node
        head = newNode;

        // 6. Increment size
        size++;
    }

    public void addLast(T value) {
        // 1. Create a new node containing value
        Node<T> newNode = new Node<>(value);

        // 2. Set the new node's prev reference to the existing tail
        newNode.prev = tail;

        // 3. If the list is empty, update head to reference the new node
        if (size == 0) {
            head = newNode;
        } else {
            // 4. Otherwise, update the existing tail's next reference to the new node
            tail.next = newNode;
        }

        // 5. Update tail to reference the new node
        tail = newNode;

        // 6. Increment size
        size++;
    }

    public T removeFirst() {
        // 1. Throw a NoSuchElementException if the list is empty
        if (size == 0) {
            throw new NoSuchElementException("List is empty");
        }

        // 2. Store the head's data in a temporary variable
        T removedValue = head.data;

        // 3. Move head forward to the next node
        head = head.next;

        // 4. Decrement size
        size--;

        // 5. If the list is now empty, set tail to null
        if (size == 0) {
            tail = null;
        } else {
            // 6. Otherwise, clear the new head's prev reference
            head.prev = null;
        }

        // 7. Return the removed value
        return removedValue;
    }

    public T removeLast() {
        // 1. Throw a NoSuchElementException if the list is empty
        if (size == 0) {
            throw new NoSuchElementException("List is empty");
        }

        // 2. Store the tail's data in a temporary variable
        T removedValue = tail.data;

        // 3. Move tail backward using its prev reference
        tail = tail.prev;

        // 4. Decrement size
        size--;

        // 5. If the list is now empty, set head to null
        if (size == 0) {
            head = null;
        } else {
            // 6. Otherwise, clear the new tail's next reference
            tail.next = null;
        }

        // 7. Return the removed value
        return removedValue;
    }

    public T get(int index) {
        // 1. Validate the index and throw IndexOutOfBoundsException if invalid
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }

        // 2. Declare a temporary Node<T> reference
        Node<T> current;

        // 3. Determine whether the index is in the first or second half
        if (index < size / 2) {
            // 4. First half: start at head and traverse forward
            current = head;
            for (int i = 0; i < index; i++) {
                current = current.next;
            }
        } else {
            // 5. Second half: start at tail and traverse backward
            current = tail;
            for (int i = size - 1; i > index; i--) {
                current = current.prev;
            }
        }

        // 6. Return the appropriate node's data
        return current.data;
    }

    public int size() {
        return size;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");

        Node<T> current = head;
        while (current != null) {
            sb.append(current.data);
            if (current.next != null) {
                sb.append(", ");
            }
            current = current.next;
        }

        sb.append("]");
        return sb.toString();
    }

    public void printBackward() {
        // 1. Create a StringBuilder
        StringBuilder sb = new StringBuilder();

        // 2. Append the opening bracket
        sb.append("[");

        // 3. Start your temporary reference at tail
        Node<T> current = tail;

        // 4. Traverse while the current node exists
        while (current != null) {
            // 5. Append the current node's data
            sb.append(current.data);

            // 6. Append a comma and space if a previous node exists
            if (current.prev != null) {
                sb.append(", ");
            }

            // 7. Move backwards using prev
            current = current.prev;
        }

        // 8. Append the closing bracket
        sb.append("]");

        // 9. Print the completed string
        System.out.println(sb.toString());
    }

    public void addAt(int index, T value) {
        // 1. Validate the index and throw an exception if invalid
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }

        // 2. If inserting at index 0, reuse addFirst() and return
        if (index == 0) {
            addFirst(value);
            return;
        }

        // 3. If inserting at index size, reuse addLast() and return
        if (index == size) {
            addLast(value);
            return;
        }

        // 4. Traverse to the node currently occupying the requested index
        Node<T> current;
        if (index < size / 2) {
            current = head;
            for (int i = 0; i < index; i++) {
                current = current.next;
            }
        } else {
            current = tail;
            for (int i = size - 1; i > index; i--) {
                current = current.prev;
            }
        }

        // 5. Create your new node
        Node<T> newNode = new Node<>(value);

        // 6. Connect the new node to both neighboring nodes
        newNode.prev = current.prev;
        newNode.next = current;

        // 7. Update both neighboring nodes to reference the new node
        current.prev.next = newNode;
        current.prev = newNode;

        // 8. Increment size
        size++;
    }

    public T removeAt(int index) {
        // 1. Validate the index
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }

        // 2. If removing index 0, reuse removeFirst()
        if (index == 0) {
            return removeFirst();
        }

        // 3. If removing the last index, reuse removeLast()
        if (index == size - 1) {
            return removeLast();
        }

        // 4. Traverse to the requested node using your bidirectional approach
        Node<T> current;
        if (index < size / 2) {
            current = head;
            for (int i = 0; i < index; i++) {
                current = current.next;
            }
        } else {
            current = tail;
            for (int i = size - 1; i > index; i--) {
                current = current.prev;
            }
        }

        // 5. Store the node's data in a temporary variable
        T removedValue = current.data;

        // 6. Connect the previous neighbor directly to the following neighbor
        current.prev.next = current.next;

        // 7. Connect the following neighbor directly to the previous neighbor
        current.next.prev = current.prev;

        // 8. Decrement size
        size--;

        // 9. Return the removed value
        return removedValue;
    }
}