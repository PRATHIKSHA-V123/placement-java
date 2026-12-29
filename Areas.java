import java.util.Scanner;
abstract class shape{
    abstract double calc_area();
    abstract void display();
}
class circle extends shape{
    double r;
    double pi = 3.14;
    circle(double r){
        this.r = r;
    }
    @Override
    double calc_area(){
        return pi * r;
    }
    void display(){
        System.out.println("The Area of circle is:" + calc_area());
    }
}
class rectangle extends shape{
    double l;
    double b;
    rectangle(double l,double b){
        this.l = l;
        this.b = b;
    }
    @Override
    double calc_area(){

        return l * b;
    }
    void display(){
        System.out.println("The Area of rectangle is:"+ calc_area());
    }
}
class triangle extends shape{
    double b1;
    double h;
    triangle(double b1, double h){
        this.b1 = b1;
        this.h = h;
    }
    @Override
    double calc_area(){
        return 0.5 * b1 * h;
    }
    void display(){
        System.out.println("The area of Triangle is:"+calc_area());
    }
}
public class Areas{
    public static void main(String[] arg){
        Scanner sc = new Scanner(System.in);
        double r = sc.nextDouble();
        double l = sc.nextDouble();
        double b = sc.nextDouble();
        double b1 = sc.nextDouble();
        double h = sc.nextDouble();
        shape s = new circle(r);
        s.calc_area();
        s.display();
        shape s1 = new rectangle(l,b);
        s1.calc_area();
        s1.display();
        shape s2 = new triangle(b1,h);
        s2.calc_area();
        s2.display();
    }
}