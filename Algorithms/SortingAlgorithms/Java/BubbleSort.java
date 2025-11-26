import java.util.Random;

public class BubbleSort {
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

        for (int i = 0; i < arrSize - 1; i++) {
            for (int j = 0; j < arrSize - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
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
