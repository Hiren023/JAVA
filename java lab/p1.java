class ArraySum {

    void sumArray(int arr[]) {
        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }

        System.out.println("Sum = " + sum);
    }

    public static void main(String[] args) {
        ArraySum obj = new ArraySum();

        int arr[] = {10, 20, 30, 40, 50};

        obj.sumArray(arr);
    }
}