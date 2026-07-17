import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListOperations {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read the initial size of the list
        int n = scanner.nextInt();
        ArrayList<Integer> list = new ArrayList<>();

        // Populate the array with the starting integers
        for (int i = 0; i < n; i++) {
            list.add(scanner.nextInt());
        }

        // Read the number of modification queries (Insert / Delete)
        int q = scanner.nextInt();
        for (int i = 0; i < q; i++) {
            String queryType = scanner.next(); // read the command string

            if (queryType.equalsIgnoreCase("Insert")) {
                int index = scanner.nextInt(); // where to insert
                int value = scanner.nextInt(); // what value to insert
                if (index >= 0 && index <= list.size()) {
                    list.add(index, value); // built-in ArrayList method to insert at specific index
                }
            } else if (queryType.equalsIgnoreCase("Delete")) {
                int index = scanner.nextInt(); // which index to remove
                if (index >= 0 && index < list.size()) {
                    list.remove(index); // built-in method to drop an element
                }
            }
        }

        // Print the final list state on a single line separated by spaces
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i) + (i == list.size() - 1 ? "" : " "));
        }
        System.out.println();

        scanner.close();
    }
}
