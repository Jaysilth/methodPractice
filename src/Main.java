import java.util.Scanner;

public class Main {

    public static void main(String[] args){
        // ===============================
        // THIS PROGRAM DEMONSTRATES METHODS
        // AND METHOD OVERLOADING IN JAVA
        // ===============================

        // Create Scanner object to read input from the user
        Scanner scanner = new Scanner(System.in);

        // Ask user to choose the type of number
        System.out.print("enter 1 for whole number or 2 for decimal number: ");


        // Store user's choice
        int choice = scanner.nextInt();

        // If user chooses integer
        if (choice == 1){
            System.out.print("enter integer number: ");
            int a = scanner.nextInt();

            // Call square method for int
            int result = square(a);
            System.out.println("square of " + a + " is: " + result);

            // If user chooses decimal
        } else if (choice == 2) {
            System.out.print("enter decimal number: ");
            double a = scanner.nextDouble();

            // Call square method for double
            double result = square(a);

            // Print result formatted to 2 decimal places
            System.out.printf("\n The square is: %.2f", result);

            // If user enters an invalid option
        } else {
            System.out.println("invalid choice");
        }

        //  other methods are called here
        // feel free to comment out others to see hoe each of them work
       hello();// hello method

        int result = add(1,2);
        System.out.println(result);// addition method

        sayBye();// bye method

        Scanner scanner1 = new Scanner(System.in);
        System.out.print("enter name: ");
        String userName = scanner1.nextLine();
        introduce(userName); // introduce method


        int answer = mutiplication(3,3);
        System.out.println(answer); // multiplication method


        // Close scanner to prevent memory leaks
        scanner.close();
    }

    // ===============================
    // METHODS SECTION
    // ===============================


    // Squares an integer
    static int square(int a){
        return a * a;
    }

    // Squares a decimal number (method overloading)
    static double square(double a){
        return a * a;
    }

    // Prints a greeting message
    static void hello(){
        System.out.println("\nYo wagwan, I am Charles");
    }

    // Adds two integers and returns the result
    static int add(int a, int b){
        return a + b;
    }

    // Prints a goodbye message
    static void sayBye(){
        System.out.println("bye");
    }

    // Prints an introduction using a name
    static void introduce(String name){
        System.out.println("My name is " + name);
    }

    // Multiplies two integers
    static int mutiplication(int a, int b){
        return a * b;
    }


}
