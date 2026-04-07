import java.util.Scanner;

public class Comparison {

    public static void main(String [] args){
        Scanner input = new Scanner(System.in);

        int Num1;
        int Num2;

        System.out.print("Enter the first value: ");
        Num1 = input.nextInt();

        System.out.print("Enter the second Value: ");
        Num2 = input.nextInt();

        if(Num1 > Num2){
            System.out.println(Num1 + " > " + Num2);
        } else if(Num1 == Num2) {
            System.out.println("The Values are the same");
        } else if(Num2 > Num1){
            System.out.println(Num2 + " > " + Num1);
        }


    }
}
