import java.util.Scanner;
public class practice6{
    public static void main(String[] arg){
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter the units:");
        int units=sc.nextInt();

        double bill=0;
        if(units<=0){
            System.out.println("Invail input");
        } else if(units<=100){
            bill=units*1.5;
        } else if(units<=200){
            bill=units*2.5;
        } else if(units<=300){
            bill=units*3.5;
        } else {
            bill=units*4.5;
        }
        System.out.println("bill amount:" +bill);
    }
}