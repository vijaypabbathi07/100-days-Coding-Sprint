import java.util.Scanner;
import java.util.Stack;
public class Main {
    // Placeholder for user logic function
    public static int userLogic(String[] ops) {
        /*
        Write your logic here.
        Parameters:
            ops (String[]): Array of operations as strings
        Returns:
            int: Computed result based on the problem statement
        */
        Stack<Integer> stack = new Stack<>();
        for( int i=0; i < ops.length; i++){
            String op = ops[i];
            if(!op.equals("C") && !op.equals("D") && !op.equals("+")){
                int num = Integer.parseInt(op);
                stack.push(num);
            }
            else if(op.equals("D")){
                int last = stack.peek();
                stack.push(last * 2);
            }
            else if(op.equals("C")){
                stack.pop();
            }
            else if(op.equals("+")){
                int last =stack.pop();
                int secondLast = stack.peek();
                stack.push(last);
                stack.push(last + secondLast);
            }
        }
        int sum = 0;
        for(int score : stack){
            sum +=score;
        }
        return sum; // Placeholder return statement
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt(); // Input for number of operations
        String[] ops = new String[n];
        
        // Input array of operations
        for (int i = 0; i < n; ++i) {
            ops[i] = scanner.next();
        }
        
        // Call user logic function and print the output
        int result = userLogic(ops);
        System.out.println(result);
    }
}
