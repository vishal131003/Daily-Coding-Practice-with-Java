import java.util.Scanner;

public class day3 {
    public static int peopleAwareOfSecret(int n, int delay, int forget) {
        int MOD = 1000000007;
        long[] dp = new long[n + 1]; 
        dp[1] = 1;  
        long sharing = 0; 

        for (int day = 2; day <= n; day++) {
            if (day - delay >= 1) {
                sharing = (sharing + dp[day - delay]) % MOD;
            }
            if (day - forget >= 1) {
                sharing = (sharing - dp[day - forget] + MOD) % MOD;
            }
            dp[day] = sharing;
        }
        long result = 0;
        for (int day = n - forget + 1; day <= n; day++) {
            if (day >= 1) result = (result + dp[day]) % MOD;
        }
        return (int) result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        System.out.print("Enter delay: ");
        int delay = sc.nextInt();

        System.out.print("Enter forget: ");
        int forget = sc.nextInt();

        System.out.println("People aware of secret at day " + n + ": " +
                           peopleAwareOfSecret(n, delay, forget));
    }
}
