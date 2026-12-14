package arrayProgram;


import java.util.HashSet;

public class MulipleNumberMissing {
    public static void main(String[] args) {

        int[] arr = {1, 3, 8, 10};

        HashSet<Integer> hs = new HashSet<>();

        // Add all array elements to HashSet
        for (int n : arr) {
            hs.add(n);
        }

        // Print missing numbers from 1 to 10
        for (int i = 1; i <= 10; i++) {
            if (!hs.contains(i)) {
                System.out.print(i + " ");
            }
        }
    }
}
