public class Printfstatement {
    public static void main(String[] args){
        String name = "yeswanth";
        int age = 22;
        Double score  = 8.53;
        char first_letter = 'y';
        boolean isStudent = true;

        System.out.printf("Hello %s\n",name);
        System.out.printf("your first letter is %c\n", first_letter);
        System.out.printf("Your age is %d\n", age);
        System.out.printf("your score is %f\n", score);
        System.out.printf("Are you a student of uni %b\n", isStudent);

        System.out.printf("%s is %d old and he has a gpa of %.2f\n",name,age,score);
    }
}
