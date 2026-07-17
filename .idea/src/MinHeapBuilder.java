import java.util.Arrays;

public class MinHeapBuilder {

    // Core heapify procedure (sift down process) to preserve Min-Heap properties
    public static void heapify(int[] arr, int n, int i) {
        int smallest = i;          // Start by assuming the root (current node) is the smallest
        int left = 2 * i + 1;      // Standard formula for left child index
        int right = 2 * i + 2;     // Standard formula for right child index

        // If left child exists and is smaller than our current smallest
        if (left < n && arr[left] < arr[smallest]) {
            smallest = left;
        }

        // If right child exists and is even smaller than what we found so far
        if (right < n && arr[right] < arr[smallest]) {
            smallest = right;
        }

        // If the smallest node is not the original root, we must swap them
        if (smallest != i) {
            int swap = arr[i];
            arr[i] = arr[smallest];
            arr[smallest] = swap;

            // Recursively heapify the lower subtree affected by this swap operation
            heapify(arr, n, smallest);
        }
    }

    // Method to convert an unsorted raw array into a valid Min-Heap structure
    public static void buildHeap(int[] arr) {
        int n = arr.length;

        // Start from the last non-leaf node index (n/2 - 1) and run heapify going upwards to the root.
        // We skip leaf nodes because single leaves are already valid heaps by default.
        for (int i = (n / 2) - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }
    }

    public static void main(String[] args) {
        int[] arr = {39, 23, 14, 45, 12, 5, 8};
        System.out.println("Original: " + Arrays.toString(arr));

        buildHeap(arr);

        System.out.println("Min-Heap: " + Arrays.toString(arr));
    }
}