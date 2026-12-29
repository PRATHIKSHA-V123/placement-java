import java.util.Scanner;

public class largest{
    public static void main(String[] args){

        Scanner sc=new Scanner(System.in);

        System.out.print("Enter num1:");
        int num1 = sc.nextInt();

        System.out.print("Enter num2:");
        int num2 = sc.nextInt();

        if(num1>num2){
            System.out.println("The largest num:" +num1);
        } else {
            System.out.println("The largest num:" +num2);
        }
        sc.close();
    }
}