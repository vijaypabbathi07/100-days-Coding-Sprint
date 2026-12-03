import java.util.Scanner;

public class Main {
    public static int highestAltitude(int n, int[] arr) {
        // Write your logic here
        int altitude=0;
        int maxAltitude=0;
        for(int i=0; i<n; i++){
            altitude += arr[i];
            maxAltitude = Math.max(maxAltitude , altitude);
        }

        return maxAltitude; // Placeholder return
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int result = highestAltitude(n, arr);
        System.out.println(result);
    }
}
                            
