class ArrayAverage {

    void avgArray(int arr[]) {
        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }

        double average = (double) sum / arr.length;

        System.out.println("Average = " + average);
    }

    public static void main(String[] args) {
        ArrayAverage obj = new ArrayAverage();

        int arr[] = {10, 20, 30, 40};

        obj.avgArray(arr);
    }
}