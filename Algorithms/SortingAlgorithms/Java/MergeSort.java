import java.util.Random;

public class MergeSort {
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

        var sortedArray = mergeSort(arr);

        System.out.println(" ");

        System.out.println(" After ");

        System.out.println(" ");

        for (int i = 0; i < arrSize; i++) {
            System.out.print(" " + sortedArray[i]);
        }
        System.out.println(" ");

        for (int i = 0; i < sortedArray.length - 1; i++) {
            // If an element is greater than its successor, the array is not sorted.
            if (sortedArray[i] > sortedArray[i + 1]) {
                System.out.println("Array is not sorted!");
                return;
            }
        }

        System.out.println("Array is sorted!");
    }

    public static int[] mergeSort(int[] arr) {
        int arrSize = arr.length;
        if (arrSize < 2) {
            return arr;
        }

        if (arrSize == 2) {
            if (arr[0] > arr[1]) {
                int temp = arr[0];
                arr[0] = arr[1];
                arr[1] = temp;
            }
            return arr;
        }

        int leftLength = arrSize / 2;
        int rightLength = arrSize - leftLength;

        int[] leftArray = new int[leftLength];
        int[] rightArray = new int[rightLength];

        for (int i = 0; i < leftLength; i++) {
            leftArray[i] = arr[i];
        }

        for (int i = 0; i < rightLength; i++) {
            rightArray[i] = arr[i + leftLength];
        }

        return (mergeArrays(mergeSort(leftArray), mergeSort(rightArray)));

    }

    public static int[] mergeArrays(int[] firstArray, int[] secondArray) {
        int firstLength = firstArray.length;
        int secondLength = secondArray.length;

        int[] retArray = new int[firstLength + secondLength];

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < firstLength && j < secondLength) {
            if (firstArray[i] < secondArray[j]) {
                retArray[k] = firstArray[i];
                i++;
            } else {
                retArray[k] = secondArray[j];
                j++;
            }
            k++;
        }

        while (i < firstLength) {
            retArray[k] = firstArray[i];
            i++;
            k++;
        }

        while (j < secondLength) {
            retArray[k] = secondArray[j];
            j++;
            k++;
        }

        return retArray;
    }
}
