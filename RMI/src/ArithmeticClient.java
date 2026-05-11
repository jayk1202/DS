

import java.rmi.Naming;
import java.util.Scanner;

public class ArithmeticClient {

    public static void main(String[] args) {

        try {

            ArithmeticService arithmeticService =
                    (ArithmeticService)
                            Naming.lookup(
                                    "rmi://localhost:2117/ArithmeticService");

            Scanner scanner =
                    new Scanner(System.in);

            int choice;

            do {

                System.out.println("\n1. Add");
                System.out.println("2. Subtract");
                System.out.println("3. Multiply");
                System.out.println("4. Divide");
                System.out.println("5. Exit");

                System.out.print(
                        "Enter your choice: ");

                choice =
                        scanner.nextInt();

                if(choice >= 1 && choice <= 4) {

                    System.out.print(
                            "Enter first number: ");

                    double num1 =
                            scanner.nextDouble();

                    System.out.print(
                            "Enter second number: ");

                    double num2 =
                            scanner.nextDouble();

                    double result;

                    switch(choice) {

                        case 1:

                            result =
                                    arithmeticService.add(
                                            num1,
                                            num2);

                            System.out.println(
                                    "Addition Result = "
                                            + result);

                            break;

                        case 2:

                            result =
                                    arithmeticService.subtract(
                                            num1,
                                            num2);

                            System.out.println(
                                    "Subtraction Result = "
                                            + result);

                            break;

                        case 3:

                            result =
                                    arithmeticService.multiply(
                                            num1,
                                            num2);

                            System.out.println(
                                    "Multiplication Result = "
                                            + result);

                            break;

                        case 4:

                            result =
                                    arithmeticService.divide(
                                            num1,
                                            num2);

                            System.out.printf(
                                    "Division Result = %.2f\n",
                                    result);

                            break;
                    }
                }

                else if(choice == 5) {

                    System.out.println(
                            "Exiting...");
                }

                else {

                    System.out.println(
                            "Invalid Choice");
                }

            } while(choice != 5);

            scanner.close();
        }

        catch(Exception e) {

            e.printStackTrace();
        }
    }
}