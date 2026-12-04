import java.util.*;

public class Main {
    public static int goodSum(int N, int[] A) {
        // Write your logic here
        int[] stack = new int[N];
        int top=-1;
        for(int i=0; i<N; i++){
            if(A[i] >= 0){
                stack[++top] = A[i];
            }
            else{
                int required=Math.abs(A[i]);
                int sum=0;
                while(top >= 0 && sum < required){
                    sum += stack[top];
                    top--;
                }
                stack[++top] = required;
            }
        }
        int answer = 0;
        for(int i=0; i<=top; i++){
            answer +=stack[i];
        }
        
        return answer;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();  // First input is the integer N
        int[] A = new int[N];
        for (int i = 0; i < N; i++) {
            A[i] = sc.nextInt();  // Remaining input is the array of integers
        }
        
        // Call user logic function and print the output
        int result = goodSum(N, A);
        System.out.println(result);
    }
}
