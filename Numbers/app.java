package Numbers;

public class app {
    public static void main(String[] args) {
        int[] arr = {1, 1, 1, 1, 2, 2, 5, 5, 6, 6, 8};

        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] == arr[i + 1]) {
                System.out.println(arr[i]);

                // Skip all duplicate occurrences
                while (i < arr.length - 1 && arr[i] == arr[i + 1]) {
                    i++;
                }
            } else {
                continue;
            }
        }
    }
}