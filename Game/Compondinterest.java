package Game;
import java.util.Scanner;

public class Compondinterest {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        double principal;
        double rate;
        int timescompound;
        int years;
        double amount;

        System.out.println("Enter the principal amount; ");
        principal = sc.nextDouble();

        System.out.println("Enter teh interest rate(in %) : ");
        rate = sc.nextDouble() / 100;

        System.out.println("Enter the # of times compounded per year:");
        timescompound = sc.nextInt();

        System.out.println("Enter no of # year : ");
        years = sc.nextInt();


        amount = principal * Math.pow(1+ rate/ timescompound,timescompound * years);

        System.out.println(amount);
        sc.close();
    }
}
