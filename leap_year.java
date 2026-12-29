import java.util.Scanner;

public class leap_year{
    public static void main(String[] arg){

        Scanner sc=new Scanner(System.in);

        System.out.print("Enter a year:");
        int year=sc.nextInt();

        if(year%4==0 ||year%400==0 && year%100!=0){
            System.out.println("The year is leap year.");
        } else {
            System.out.println("The year is not leap year.");
        }
    }
}