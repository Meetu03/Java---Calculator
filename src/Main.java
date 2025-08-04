import java.util.Scanner;

class Calculator{

    //Addition
    public static double addition(double a, double b)
    {
        return a + b;
    }
    //Subtraction
    public static double subtraction(double a, double b)
    {
        return a - b;
    }
    //Multiplication
    public static double multiplication(double a, double b)
    {
        return a * b;
    }
    //Division
    public static double division(double a, double b)
    {
        if ( b == 0)
        {
            System.out.println("Can't Divide By Zero...");
            return 0;
        }
        return a / b;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        boolean operations = true;

        System.out.println("~~~ Java Console Calculator ~~~");

        while (operations)
        {
            System.out.println("\nSelect operation: ");
            System.out.println("+, Addition");
            System.out.println("-, Subtraction");
            System.out.println("*, Multiplication");
            System.out.println("/, Division");

            //Exit calculator
            System.out.println("#, Exit Calculator");

            System.out.print("Enter Your Choice: ");
            int choice = scanner.next().charAt(0);

            if (choice == '#')
            {
                System.out.println("Exiting Calculator, Good Bye !");
                break;
            }

            System.out.print("Enter Your First Num: ");
            double num1 = scanner.nextDouble();
            System.out.print("Enter Your Second Num: ");
            double num2 = scanner.nextDouble();

            double result = 0;

            switch (choice)
            {
                case '+' :
                    result = addition(num1, num2);
                    System.out.println("Result: " + result);
                    break;

                case '-':
                    result = subtraction(num1, num2);
                    System.out.println("Result: " + result);
                    break;

                case '*':
                    result = multiplication(num1, num2);
                    System.out.println("Result: " + result);
                    break;

                case '/':
                    result = division(num1, num2);
                    System.out.println("Result: " + result);
                    break;

                default:
                    System.out.println("Invalid Choice, Please Try Again...");
            }
        }
        scanner.close();
    }
}