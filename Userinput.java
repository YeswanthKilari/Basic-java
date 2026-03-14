import java.util.Scanner;

public class Userinput {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);


        System.out.println("Enter your name: ");
        String name = sc.nextLine();
        System.out.println("Enter you age: ");
        int age = sc.nextInt();
        System.out.println("Enter your GPA: ");
        double gpa = sc.nextDouble();
        System.out.println("Enter your student status: ");
        Boolean isStudent = sc.nextBoolean();
        System.out.println("Enter your price: ");
        double price = sc.nextDouble();

        sc.close();
        System.out.println("Your name is " + name + " and your age is " + age + " and your GPA is " + gpa + " and your student status is " + isStudent + " and your price is " + price);
    }
}
