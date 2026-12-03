import java.util.InputMismatchException;
import java.util.Scanner;
import SamplePackage.MyClass;

public class App {
    public static void main(String[] args) {
        Scanner usinpt = new Scanner(System.in);
        int choice = -1;

        while (choice != 0) {
           System.out.println("\n----------------------------------------");
            System.out.println("        M E N U  O P T I O N S");
            System.out.println("----------------------------------------");
            System.out.println("[1] - Temperature Converter");
            System.out.println("[2] - Even Number Checker");
            System.out.println("[3] - Inches to Centimeter Converter");
            System.out.println("[4] - Area of a Rectangle");
            System.out.println("[5] - Add Range of Numbers");
            System.out.println("[0] - Exit");
            System.out.print("Enter your Choice: ");

            try {
                choice = usinpt.nextInt();

                switch (choice) {
                    case 1:
                        System.out.print("Enter Celsius: ");
                       double c = usinpt.nextDouble();
                          double f = MyClass.celsiusToFahrenheit(c);
                        System.out.println("Fahrenheit: " + f); 
                        break;

                    case 2:
                        System.out.print("Enter a number: ");
                            int num = usinpt.nextInt();
                        String result = MyClass.isEven(num);
                          System.out.println(result);
                  break;

                    case 3:
                     System.out.print("Enter inches: ");
                        double in = usinpt.nextDouble();
                          MyClass.inchesToCmConverter(in);
                        break;

                    case 4:
                        System.out.print("Enter length: ");
                         double l = usinpt.nextDouble();
                            System.out.print("Enter width: ");
                        double w = usinpt.nextDouble();
                         double area = MyClass.areaOfRectangle(l, w);
                             System.out.println("Area: " + area);
                      break;

                    case 5:
                        System.out.print("Start Num: ");
                        int start = usinpt.nextInt();
           System.out.print("End Num: ");
                        int end = usinpt.nextInt();
                   int sum = MyClass.addRangeOfNumbers(start, end);
                        System.out.println("The sum of the number between " + start + " and " + end + " is: " + sum);
      break;

                    case 0:
                        System.out.println("Program terminated.");
                        break;

                    default:
                        System.out.println("Invalid choice. Enter 0-5 only.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter numbers only.");
                    usinpt.nextLine();
                choice = -1;
            }
        }

        usinpt.close();
    }
}