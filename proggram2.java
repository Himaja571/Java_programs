import java.util.HashSet;

class Main {
    public static void main(String[] args) {

        int n = 5;
        int[] arr = {1, 2, 3, 5};

        HashSet<Integer> set = new HashSet<>();

        // Store array elements in HashSet
        for (int i = 0; i < arr.length; i++) {
            set.add(arr[i]);
        }

        // Check which number is missing
        for (int i = 1; i <= n; i++) {

            if (!set.contains(i)) {
                System.out.println("Missing number: " + i);
                break;
            }
        }
    }
}