import java.util.Scanner;
public class sum{
    static int SumOfDigits(int n){
        if (n == 0){
            return 0;
        } else {
            return(n%10)+SumOfDigits(n/10);
        }
    }
    public static void main(String[] arg){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(SumOfDigits(n));
    }
}