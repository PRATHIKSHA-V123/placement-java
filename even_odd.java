import java.util.Scanner;
public class even_odd{
    public static void main(String[] arg){

        Scanner sc=new Scanner(System.in);

        System.out.print("Enter a num:");
        int num=sc.nextInt();

        if(num%2==0){
            System.out.println("The num is even.");
        } else {
            System.out.println("The num is odd");
        }
        sc.close();
    }
}