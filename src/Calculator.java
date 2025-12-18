import java.util.Scanner;

public class Calculator {
    public static void calculator(double a,double b,String operation){
        switch (operation){
            case "addition":
                System.out.println("Result = "+(a+b));
                break;
            case "subtraction":
                System.out.println("Result = "+(a-b));
                break;
            case "multiplication":
                System.out.println("Result = "+(a*b));
                break;
            case "division":
                if(b!=0){
                    System.out.println("Result = "+(a/b));
                }else System.out.println("Cannot divide by zero");
                break;
            default:
                System.out.println("Invalid");
        }
    }

    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        System.out.println("enter a number");
        double a=scanner.nextDouble();
        System.out.println("enter another number");
        double b=scanner.nextDouble();

        scanner.nextLine();

        System.out.println("enter operation");
        String operation=scanner.nextLine();

        calculator(a,b,operation);

        scanner.close();
    }
}
