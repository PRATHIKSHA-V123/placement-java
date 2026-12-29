import java.util.Scanner;
class recursion{
    static int factorial(int n){
        if(n == 0|| n==1){
            return 1;
        }
        return n * factorial(n - 1);
    }
    public static void main(String[] arg){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int result = factorial(num);
        System.out.println(result);
        sc.close();
    }
}