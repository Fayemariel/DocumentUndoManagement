package documentundomanagement;

/**
 * Stack of action records (last in, first out), built on StackedLinkedList.
 * The list keeps track of its own size, so this class simply delegates to it.
 */
public class ActionStack {

    private final StackedLinkedList stack = new StackedLinkedList();

    // Add an action on top of the stack (null is ignored)
    public void push(ActionRecord action) {

        if (action == null) {
            return;
        }

        stack.push(action);
    }

    // Remove and return the top action, or null if the stack is empty
    public ActionRecord pop() {
        return stack.pop();
    }

    // Look at the top action without removing it, or null if empty
    public ActionRecord peek() {
        return stack.peek();
    }

    public boolean isEmpty() {
        return stack.isEmpty();
    }

    public int size() {
        return stack.size();
    }

    // Remove every action
    public void clear() {
        stack.clear();
    }

    // Print the stack from top to bottom
    public void display() {
        stack.display();
    }

        // Returns the actions from top to bottom; the stack stays unchanged
    public ActionRecord[] toArray() {

        ActionRecord[] result = new ActionRecord[stack.size()];
        StackedLinkedList temp = new StackedLinkedList();

        // Move everything to a temporary stack, recording the order (top first)
        for (int i = 0; i < result.length; i++) {
            ActionRecord record = stack.pop();
            result[i] = record;
            temp.push(record);
        }

        // Move everything back so the original order is restored
        while (!temp.isEmpty()) {
            stack.push(temp.pop());
        }

        return result;
    }
}