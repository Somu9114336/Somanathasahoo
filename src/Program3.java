import java.util.Scanner;

public class Program3 {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        System.out.println("enter a number");
        int inputNumber=scanner.nextInt();

        int temp;
        if(inputNumber%2==0){
            temp=inputNumber-1;
        }else temp=inputNumber;

        int num=1;
        for (int i = 0; i < temp; i++) {
            System.out.print(num);
            System.out.print(" ");
            num+=2;
        }
    }
}
