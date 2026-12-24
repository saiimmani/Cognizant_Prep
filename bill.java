import java.util.Scanner;
public class Solution {
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int pizza = sc.nextInt(), puffs = sc.nextInt(), drink = sc.nextInt();
    int total = pizza * 100 + puffs * 20 + drink * 10;

    System.out.println("Bill Details");
    System.out.println("No of pizzas: " + pizza);
    System.out.println("No of puffs: "+ puffs);
    System.out.println("No of cooldrinks: " + drink);

    System.out.println("Total price = " + total);
    System.out.println("ENJOY THE SHOW!!!");

    sc.close();
   
  }
}
