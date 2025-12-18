import java.util.Scanner;

public class Program2 {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("enter a number");
        int inputNumber=scanner.nextInt();

        int num=1;
        for(int i=0;i<inputNumber;i++){
            System.out.print(num);
            System.out.print(" ");
            num+=2;
        }
    }
}
