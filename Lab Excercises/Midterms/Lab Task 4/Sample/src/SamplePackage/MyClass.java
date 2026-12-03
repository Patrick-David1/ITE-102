package SamplePackage;

public class MyClass {

    public static double celsiusToFahrenheit(double celsius) {
        double f = (celsius * 1.8) + 32;
        return f;
    }

    public static String isEven(int number) {
        String res = "";
        if (number % 2 == 0) {
            res = "The number is Even";
        }
        else {
            res = "The number is Odd";
        }
        return res;
    }

    public static void inchesToCmConverter(double inches) {
        double cm;
        cm = inches * 2.4;
        System.out.println(inches + " inches is equal to " + cm + " cms.");
    }

    public static double areaOfRectangle(double length, double width) {
        double area = length * width;
        return area;
    }

    public static int addRangeOfNumbers(int start, int end) {
        if (start > end) {
            return 0;
        }
        int total = start + addRangeOfNumbers(start + 1, end);
        return total;
    }
}