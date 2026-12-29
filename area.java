public class area{
    static void circle(double num1){
        double pi = 3.14;
        double circle = pi * num1 * num1;
        System.out.println("The area of circle is " + circle);
    }
    static void rectangle(int num1,int num2){
        int rectangle = num1 * num2;
        System.out.println("The area of rectangle is " + rectangle);
    }
    static void square(int num1){
        System.out.println("The area of square is " + num1*num1);
    }
    public static void main(String[] arg){
        circle(4);
        rectangle(4,5);
        square(6);
    }
}