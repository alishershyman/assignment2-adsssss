import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListQueries {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read the total number of lines
        int n = scanner.nextInt();

        // Create a 2D ArrayList (a dynamic array of arrays)
        ArrayList<ArrayList<Integer>> lines = new ArrayList<>();

        // Fill our 2D list with the input data
        for (int i = 0; i < n; i++) {
            int d = scanner.nextInt(); // how many numbers are in the current line
            ArrayList<Integer> currentLine = new ArrayList<>();
            for (int j = 0; j < d; j++) {
                currentLine.add(scanner.nextInt()); // add numbers to the specific line
            }
            lines.add(currentLine); // push the completed line into the main list
        }

        // Read the total number of element lookups (queries)
        int q = scanner.nextInt();
        for (int i = 0; i < q; i++) {
            int x = scanner.nextInt(); // line number (1-based index from the task)
            int y = scanner.nextInt(); // position in that line (also 1-based index)

            // Java uses 0-based indexing, so we need to subtract 1
            int lineIdx = x - 1;
            int posIdx = y - 1;

            // Check boundaries to avoid IndexOutOfBoundsException
            if (lineIdx >= 0 && lineIdx < lines.size() && posIdx >= 0 && posIdx < lines.get(lineIdx).size()) {
                System.out.println(lines.get(lineIdx).get(posIdx)); // output the found number
            } else {
                System.out.println("ERROR!"); // print error if coordinates are invalid
            }
        }

        scanner.close();
    }
}