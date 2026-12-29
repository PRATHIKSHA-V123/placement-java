import java.util.Scanner;
class ternary{
    public static void main(String[] arg){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number to find a day: ");
        int num= sc.nextInt();
        String ans = (num%2==0)? "even" : "odd"; 
        System.out.print("Number is "+ans);

    }
}
        