
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int tickets = sc.nextInt();
        char refreshment = sc.next().charAt(0);
        char coupon = sc.next().charAt(0);
        char circle = sc.next().charAt(0);

        if (tickets < 5 || tickets > 40) {
            System.out.println("Minimum of 5 and Maximum of 40 Tickets");
        }
        else if (circle != 'k' && circle != 'q') {
            System.out.println("Invalid Input");
        }
        else {
            double ticketCost;

            if (circle == 'k') {
                ticketCost = tickets * 75;
            } else {
                ticketCost = tickets * 150;
            }

            // 10% discount for more than 20 tickets
            if (tickets > 20) {
                ticketCost = ticketCost - (ticketCost * 0.10);
            }

            // Additional 2% coupon discount
            if (coupon == 'y') {
                ticketCost = ticketCost - (ticketCost * 0.02);
            }

            // Refreshment charges
            double refreshmentCost = 0;

            if (refreshment == 'y') {
                refreshmentCost = tickets * 50;
            }

            double total = ticketCost + refreshmentCost;

            System.out.printf("%.2f", total);
        }

        sc.close();
    }
}

