/*Get unique numbers that add up to 0 */
import java.util.Arrays;
import java.util.Scanner;
public class day1 {
    public static int[] sumZero(int n) {
        int[] result = new int[n];
        int index = 0;

        // Add pairs (-i, i)
        for (int i = 1; i <= n / 2; i++) {
            result[index++] = -i;
            result[index++] = i;
        }

        // If n is odd, add 0
        if (n % 2 == 1) {
            result[index] = 0;
        }

        return result;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // User input
        System.out.print("Enter value of n: ");
        int n = sc.nextInt();

        // Generate array
        int[] result = sumZero(n);

        // Print result
        System.out.println("Array: " + Arrays.toString(result));
    }
}
