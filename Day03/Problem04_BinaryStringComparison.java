import java.util.Scanner;
public class Main {
  public static long compareBits(String a, String b) {
    int n = a.length();
    int m = b.length();
    long[] prefix = new long[m + 1];

    for (int i = 0; i < m; i++) {
        prefix[i + 1] = prefix[i] + (b.charAt(i) - '0');
    }
    long total = 0;
    for (int i = 0; i < n; i++) {
        int ones = (int)(prefix[m - n + i + 1] - prefix[i]);

        int zeros = m - n + 1;

        if (a.charAt(i) == '0') {
            total += ones;
        } else {
            total += zeros - ones;
        }
    }
    return total;
}
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String a = scanner.next();
        String b = scanner.next();
        System.out.println(compareBits(a, b));
    }
}
