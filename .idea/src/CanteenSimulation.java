import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class CanteenSimulation {
    public static int countStudents(int[] students, int[] samsas) {
        // Students stand in a standard FIFO Queue
        Queue<Integer> studentQueue = new LinkedList<>();
        // Samsas are piled up in a LIFO Stack
        Stack<Integer> samsaStack = new Stack<>();

        // Load students into the queue in their arrival order
        for (int student : students) {
            studentQueue.add(student);
        }

        // Since the array represents the stack from top to bottom, 
        // we push items into the stack in reverse order so array[0] stays on top.
        for (int i = samsas.length - 1; i >= 0; i--) {
            samsaStack.push(samsas[i]);
        }

        // Track consecutive skips (when a student goes to the back without eating)
        int attemptsWithoutMatch = 0;

        // Loop runs until the queue is empty OR consecutive skips equal the current queue size.
        // If skips == queue size, it means every single student left in line rejected the top food item (deadlock).
        while (!studentQueue.isEmpty() && attemptsWithoutMatch < studentQueue.size()) {
            if (studentQueue.peek().equals(samsaStack.peek())) {
                // Match found! Student takes the food and leaves the line happy
                studentQueue.poll();
                samsaStack.pop();
                attemptsWithoutMatch = 0; // Reset counter since progress was made
            } else {
                // Preferences don't match. Student cycles to the back of the queue
                int temp = studentQueue.poll();
                studentQueue.add(temp);
                attemptsWithoutMatch++; // Increment the consecutive skip counter
            }
        }

        // Return the number of hungry students stuck in the queue
        return studentQueue.size();
    }

    public static void main(String[] args) {
        int[] students = {1, 1, 0, 0};
        int[] samsas = {0, 1, 0, 1};
        System.out.println("Students unable to eat: " + countStudents(students, samsas));
    }
}