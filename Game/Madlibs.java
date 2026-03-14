package Game;
import java.util.Scanner;;

public class Madlibs {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a noun (person, place, or thing): ");
        String noun = sc.nextLine();
        System.out.println("Enter a verb (action): ");
        String verb = sc.nextLine();
        System.out.println("Enter an adjective (description): ");
        String adjective = sc.nextLine();
        System.out.println("Enter an adjective2 (description): ");
        String adjective2 = sc.nextLine();


        System.out.println("Today " + noun + " " + verb + " very " + adjective + " and " + adjective2 + "."); 


        sc.close();

    }
}
