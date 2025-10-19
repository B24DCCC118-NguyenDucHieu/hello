import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            long a = sc.nextLong();
            long b = sc.nextLong();
            long result = a;
            if (a == 0 && b == 0) break;
            int m = 1000000007;
            for (int i = 2; i <= b; i++) {
                result *= a;
                result %= m;
            }
            System.out.println(result);
        }
        sc.close();
    }
}