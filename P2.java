import java.util.*;
public class Main {
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
  int litres = sc.nextInt();
if (litres <= 0) {
            System.out.println(litres + " is an Invalid Input");
    return;
        }
    int km = sc.nextInt();
  if (km <= 0) {
            System.out.println(km + " is an Invalid Input");
    return;
        }
        System.out.printf("%.2f%n", litres * 100.0 / km);
        System.out.printf("%.2f%n", (km * 0.6214) / (litres * 0.2642));
    }
}
