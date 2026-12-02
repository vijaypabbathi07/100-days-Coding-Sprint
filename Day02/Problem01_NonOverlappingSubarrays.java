import java.util.Scanner;
import java.util.HashMap;
public class Main {
    public static long calculatePairs(int n, int[] arr) {
        //step 1: calculate prefix sums
        long[] prefix = new long[n+1];

        for(int i = 0; i < n; i++){
            prefix[i+1] = prefix[i]+arr[i];
        }
        //step 2: creating HashMap to store subarray sums
        HashMap<Long, Long> map = new HashMap<>();

        //to store total no.of valid pairs
        long count = 0;

        //step 3: l is used to select the boundary index
        for( int l = 0; l < n; l++){

            //step 4: tostore subarray sums
            for(int i = 0; i < l; i++){
                long sum = prefix[l] - prefix[i];
                map.put(sum, map.getOrDefault(sum,0L) + 1);
            }

            //step 5: check subarrays starting from l
            for(int r = l; r < n; r++){
                long sum=prefix[r+1] - prefix[l];
                count += map.getOrDefault(sum,0L);
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        long result = calculatePairs(n, arr);
        System.out.println(result);
    }
}
