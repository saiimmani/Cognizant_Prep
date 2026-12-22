import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] dept = {"CSE", "ECE", "MECH"}; // string array

        int[] input = {
            sc.nextInt(),
            sc.nextInt(),
            sc.nextInt()
        }; // array

        if (input[0] < 0 || input[1] < 0 || input[2] < 0) {
            System.out.println("Input is Invalid");
        }

        else if (input[0] == input[1] && input[1] == input[2]) {
            System.out.println(
                "None of the department has got the highest placement"
            );
        }

        else {
            int top = Math.max(input[0], Math.max(input[1], input[2]));

            for (int i = 0; i < 3; i++) {
                if (input[i] == top) {
                    System.out.println(dept[i]);
                }
            }
        }

        sc.close();
    }
}
