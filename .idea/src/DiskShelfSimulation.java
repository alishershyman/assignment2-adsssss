import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class DiskShelfSimulation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt(); // number of operations

        // Using Deque (double-ended queue) to easily add/remove from both ends
        Deque<Integer> shelf = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            int operation = scanner.nextInt(); // operation code (1, 2, 3, or 4)

            if (operation == 1) {
                // Place disk from the left edge
                int diskId = scanner.nextInt();
                shelf.addFirst(diskId);
            } else if (operation == 2) {
                // Place disk from the right edge
                int diskId = scanner.nextInt();
                shelf.addLast(diskId);
            } else if (operation == 3) {
                // Remove from the left edge and print it
                if (!shelf.isEmpty()) {
                    System.out.print(shelf.pollFirst() + " ");
                }
            } else if (operation == 4) {
                // Remove from the right edge and print it
                if (!shelf.isEmpty()) {
                    System.out.print(shelf.pollLast() + " ");
                }
            }
        }
        System.out.println();
        scanner.close();
    }
}
