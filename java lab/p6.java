import java.util.HashMap;

class DominantNumber {

    void findDominant(int arr[]) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Count frequency of each element
        for (int i = 0; i < arr.length; i++) {
            if (map.containsKey(arr[i])) {
                map.put(arr[i], map.get(arr[i]) + 1);
            } else {
                map.put(arr[i], 1);
            }
        }

        // Number of unique elements
        int unique = map.size();

        System.out.println("Dominant Numbers:");

        for (int num : map.keySet()) {
            if (map.get(num) > unique) {
                System.out.print(num + " ");
            }
        }
    }

    public static void main(String[] args) {

        DominantNumber obj = new DominantNumber();

        int arr1[] = {1, 2, 3, 1, 1, 4, 5, 1, 1, 1};

        obj.findDominant(arr1);

        System.out.println();

        int arr2[] = {1, 1, 1, 2, 2, 2, 3};

        obj.findDominant(arr2);
    }
}