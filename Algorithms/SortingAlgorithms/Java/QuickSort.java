import java.util.Random;

public class QuickSort {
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
        quickSort(arr, 0, arrSize - 1);
        System.out.println(" ");

        for (int i = 0; i < arrSize; i++) {
            System.out.print(" " + arr[i]);
        }

        System.out.println(" ");

        for (int i = 0; i < arr.length - 1; i++) {
            // If an element is greater than its successor, the array is not sorted.
            if (arr[i] > arr[i + 1]) {
                System.out.println("Array is not sorted!");
                return;
            }
        }

        System.out.println("Array is sorted!");
    }

    public static void quickSort(int[] arr, int firstIndex, int lastIndex) {

        if (firstIndex >= lastIndex) {
            return;
        }

        int pivot = arr[lastIndex];
        int leftPointer = firstIndex;
        int rightPointer = lastIndex;
        while (leftPointer < rightPointer) {
            while (arr[leftPointer] <= pivot && leftPointer < rightPointer) {
                leftPointer++;
            }

            while (arr[rightPointer] >= pivot && leftPointer < rightPointer) {
                rightPointer--;
            }

            swap(arr, leftPointer, rightPointer);
        }

        swap(arr, leftPointer, lastIndex);

        quickSort(arr, firstIndex, leftPointer - 1);
        quickSort(arr, leftPointer + 1, lastIndex);
    }

    public static void swap(int[] arr, int firstIndex, int secondIndex) {
        int temp = arr[firstIndex];
        arr[firstIndex] = arr[secondIndex];
        arr[secondIndex] = temp;
    }
}
