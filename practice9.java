public class practice9{
    static void sum(int num1, int num2){
        int add = num1 + num2;
        System.out.println("The sum is " + add);
    }
    static void subtract(int num1,int num2){
        int sub = num1 - num2;
        System.out.println("The Subract is " + sub);
    }
    static void product(int num1,int num2){
        System.out.println("The Product is " + num1*num2);
    }
    static void division (double num1,double num2){
        System.out.println("The Division is " + num1/num2);
    }
    public static void main(String[] arg){
        sum(9,4);
        subtract(4,5);
        product(6,7);
        division(3,5);
    }
}