package documentundomanagement;

/**
 * Singly linked list used as a stack (last in, first out).
 * The top of the stack is the head of the list, so push and pop are O(1).
 */
public class StackedLinkedList {

    // One node of the linked list
    private static class Node {

        ActionRecord data;
        Node next;

        Node(ActionRecord data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node top;
    private int size;

    public StackedLinkedList() {
        top = null;
        size = 0;
    }

    // Add a record on top of the stack (null is ignored)
    public void push(ActionRecord value) {

        if (value == null) {
            return;
        }

        Node newNode = new Node(value);
        newNode.next = top;
        top = newNode;
        size++;
    }

    // Remove and return the top record, or null if the stack is empty
    public ActionRecord pop() {

        if (isEmpty()) {
            return null;
        }

        ActionRecord value = top.data;
        top = top.next;
        size--;

        return value;
    }

    // Look at the top record without removing it, or null if empty
    public ActionRecord peek() {

        if (isEmpty()) {
            return null;
        }

        return top.data;
    }

    public boolean isEmpty() {
        return top == null;
    }

    // Number of records currently in the stack
    public int size() {
        return size;
    }

    // Remove every record
    public void clear() {
        top = null;
        size = 0;
    }

    // Print the stack from top to bottom
    public void display() {

        if (isEmpty()) {
            System.out.println("Stack is empty.");
            return;
        }

        Node current = top;

        while (current != null) {
            System.out.println(
                current.data.getActionId() + " - "
                + current.data.getDescription()
            );

            current = current.next;
        }
    }
}