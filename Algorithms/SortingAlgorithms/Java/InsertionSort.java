import java.util.Random;

public class InsertionSort {
    public static void main(String[] args) {
        Random random = new Random();
        int arrSize = random.nextInt(50);
        int[] arr = new int[arrSize];

        for (int i = 0; i < arrSize; i++) {
            arr[i] = random.nextInt(1000);
        }

        for (int i = 0; i < arrSize; i++) {
            System.out.print(" " + arr[i]);
        }

        System.out.println("");

        for (int i = 1; i < arrSize; i++) {
            int activeItem = arr[i];
            for (int j = i - 1; j > -1; j--) {
                if (arr[j] > activeItem) {
                    arr[j + 1] = arr[j];
                    arr[j] = activeItem;
                } else {
                    break;
                }
            }
        }

        System.out.println("After sorting");

        for (int i = 0; i < arrSize; i++) {
            System.out.print(" " + arr[i]);
        }

        for (int i = 0; i < arr.length - 1; i++) {
            // If an element is greater than its successor, the array is not sorted.
            if (arr[i] > arr[i + 1]) {
                System.out.println("Array is not sorted!");
                return;
            }
        }

        System.out.println(" ");

        System.out.println("Array is sorted!");
    }
}
