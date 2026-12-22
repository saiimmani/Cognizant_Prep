import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] dept = {"CSE", "ECE", "MECH"};

        int[] c = {
            sc.nextInt(),
            sc.nextInt(),
            sc.nextInt()
        };

        if (c[0] < 0 || c[1] < 0 || c[2] < 0) {
            System.out.println("Input is Invalid");
        }

        else if (c[0] == c[1] && c[1] == c[2]) {
            System.out.println(
                "None of the department has got the highest placement"
            );
        }

        else {
            int top = Math.max(c[0], Math.max(c[1], c[2]));

            for (int i = 0; i < 3; i++) {
                if (c[i] == top) {
                    System.out.println(dept[i]);
                }
            }
        }

        sc.close();
    }
}
