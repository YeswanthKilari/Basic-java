package Game;
import java.util.Scanner;

public class Shoppingcart {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("What item would you like to buy?: ");
        String item = sc.nextLine();
        System.out.println("what is the price of the item?: ");
        double price = sc.nextDouble();
        System.out.println("how many items do you want to buy?: ");
        int quantity = sc.nextInt();


        double total = price * quantity;

        System.out.println("You have bought " + quantity + " " + item + " and the total price is $" + total);
        sc.close();
    }
}
