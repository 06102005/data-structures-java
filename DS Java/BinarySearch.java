import java.util.Scanner;

public class BinarySearch {
    public static int binarySearchIterative(int[] arr, int key) {
        int low = 0, high = arr.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[mid] == key) { 
                return mid;
            } else if (arr[mid] < key) {
                low = mid + 1; 
            } else {
                high = mid - 1; 
            }
        }
        return -1; 
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = {10, 20, 30, 40, 50, 60, 70};
        System.out.print("Enter element to search: ");
        int key = sc.nextInt();

        // Iterative call
        int result1 = binarySearchIterative(arr, key);
        if (result1 != -1)
            System.out.println("Element found at index " + result1);
        else
            System.out.println("Element not found");
    }
}
