import java.util.Stack;

public class RecursiveStackReverse {

    // Helper recursive method to push an item all the way down to the bottom of the stack
    private static void insertAtBottom(Stack<Integer> stack, int item) {
        // Base case: if stack is empty, just push it—it automatically becomes the bottom item
        if (stack.isEmpty()) {
            stack.push(item);
        } else {
            // If not empty, pop the top element and hold it in the execution call stack memory
            int temp = stack.pop();
            // Call recursively until we eventually hit the bottom
            insertAtBottom(stack, item);
            // Push back all the elements we held on our way back up
            stack.push(temp);
        }
    }

    // Main recursive method to reverse the stack (no loops allowed!)
    public static void reverse(Stack<Integer> stack) {
        // Base case: if the stack is empty, stop the recursion
        if (!stack.isEmpty()) {
            // Pop the top item
            int temp = stack.pop();
            // Recursively reverse what is left inside the stack
            reverse(stack);
            // Insert the popped item at the very bottom of the now-reversed stack
            insertAtBottom(stack, temp);
        }
    }

    public static void main(String[] args) {
        // Testing out the recursion behavior using the task example values
        Stack<Integer> stack = new Stack<>();
        stack.push(9);
        stack.push(1);
        stack.push(3);
        stack.push(5);
        stack.push(7);

        System.out.println("Original: " + stack);
        reverse(stack);
        System.out.println("Reversed: " + stack);
    }
}
