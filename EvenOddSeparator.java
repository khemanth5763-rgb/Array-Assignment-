import java.util.Arrays;

public class EvenOddSeparator {
    public static void main(String[] args) {
        int[] arr = {1, 2, 5, 4, 7, 8, 11};
        int[] result = new int[arr.length];
        int index = 0;

        for (int n : arr) if (n % 2 == 0) result[index++] = n;
        for (int n : arr) if (n % 2 != 0) result[index++] = n;

        System.out.println("Separated: " + Arrays.toString(result));
    }
}