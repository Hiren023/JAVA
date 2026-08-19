import java.util.Arrays;

class ArrayOperations {

    void sortArray(int arr[]) {
        Arrays.sort(arr);

        System.out.println("Sorted Array:");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    void searchArray(int arr[], int key) {
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                found = true;
                break;
            }
        }

        if (found)
            System.out.println("Element " + key + " found.");
        else
            System.out.println("Element " + key + " not found.");
    }

    void sumArray(int arr[]) {
        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }

        System.out.println("Sum = " + sum);
    }

    void avgArray(int arr[]) {
        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }

        double avg = (double) sum / arr.length;

        System.out.println("Average = " + avg);
    }

    public static void main(String[] args) {
        ArrayOperations obj = new ArrayOperations();

        int arr[] = {40, 10, 50, 20, 30};

        obj.sortArray(arr);
        obj.searchArray(arr, 30);
        obj.sumArray(arr);
        obj.avgArray(arr);
    }
}
