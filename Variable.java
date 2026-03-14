class Variable {
    

    // perimetive data types in java are int, double, boolean, char, byte, short, long, float the are stored in stack memory and they are faster than non perimetive data types and they are stored in 8 bytes of memory

    // Reference data types in java are String, Array, Class, Interface, Enum they are stored in heap memory and they are slower than perimetive data types and they are stored in 16 bytes of memory

    public static void main(String[] args){
        int Age = 21;
        String Name = "Yash";
        int Born_Year = 2004;
        double GPA = 7.5;
        boolean isStudent = true;

        // Exam scenario where i need to get the Hallticket number and with
        // constraints of the student is student and the student is above 18 years and the student is below 25 years then only i can get the hallticket number
    
        if(isStudent && Age > 18 && Age < 25){
            System.out.println("Hallticket number is 12345 and person name is " + Name + " and the person born year is " + Born_Year + " and the person GPA is " + GPA);
        }else{
            System.out.println("You are not eligible to get the hallticket number");
        }
    }
}