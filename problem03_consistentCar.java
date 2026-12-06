 import java.io.*;
import java.util.*;

public class Main {
    public static int countConsistentCars(String components, int n, List<String> models) {
        // User logic goes here
        HashSet<Character> set = new HashSet<>();
        for(char ch : components.toCharArray()){
            set.add(ch);
        }
        int count = 0;
        for(String model : models){
            boolean valid = true;
            for(char ch : model.toCharArray()){
                if(!set.contains(ch)){
                    valid = false;
                    break;
                }
            }
            if(valid){
                count++;
            }
        }
        return count;  // Placeholder return value
    }

    public static void main(String[] args) throws IOException {

        Scanner sc = new Scanner(System.in);

        String components = sc.next();
        int n = sc.nextInt();

        List<String> models = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            models.add(sc.next());
        }

        int result = countConsistentCars(components, n, models);

        System.out.println(result);

        sc.close();
    }
}
