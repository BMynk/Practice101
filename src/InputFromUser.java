import java.util.Scanner;

public class InputFromUser {

    public static void main(String [] args){

        Scanner input = new Scanner(System.in);


        int num1;
        int num2;
        int sum;

        System.out.print("Enter your first value: ");
        num1 = input.nextInt();

        System.out.print("Enter Your Second ValueL : ");
        num2 = input.nextInt();

        sum = num1 + num2;

        System.out.println("The sum of the two values is: "+ sum);

    }
}
