import java.util.Scanner;

public class day2 {
    public static boolean hasZero(int num) {
        String s = String.valueOf(num);
        return s.contains("0");
    }
    public static int[] getNoZeroIntegers(int n) {
        for (int a = 1; a < n; a++) {
            int b = n - a;
            if (!hasZero(a) && !hasZero(b)) {
                return new int[]{a, b};
            }
        }
        return new int[]{}; 
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // User input
        System.out.print("Enter n: ");
        int n = sc.nextInt();

        int[] result = getNoZeroIntegers(n);

        System.out.println("Result: [" + result[0] + ", " + result[1] + "]");
    }
}
