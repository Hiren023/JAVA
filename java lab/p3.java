class ReverseArray {

    void reverseArray(int arr[]) {
        System.out.println("Array in reverse order:");

        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }
    }

    public static void main(String[] args) {
        ReverseArray obj = new ReverseArray();

        int arr[] = {10, 20, 30, 40, 50};

        obj.reverseArray(arr);
    }
}