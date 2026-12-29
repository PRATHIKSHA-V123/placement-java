import java.util.Scanner;
class sample{
    public static void main (String[] arg){
        Scanner sc=new Scanner(System.in);
        int num1=sc.nextInt();
        int num2=sc.nextInt();
        int sum = Integer.sum(num1,num2);
        System.out.println(sum);
    }
}