import java.util.Scanner;
abstract class employe{
    String name;
    abstract double calc_salary();
    employe(String name){
        this.name = name;
    }
}
class full_time extends employe{
    String type;
    double salary;
    double bonus;
    full_time(String name, double salary,double bonus,String type){
        super(name);
        this.salary = salary;
        this.bonus = bonus;
        this.type = type;
    }
    @Override
    double  calc_salary(){
        return salary + bonus;
    }
    void display(){
        System.out.println("Employee Name:" +name);
        System.out.println("Employee Type:" +type);
        System.out.println("Total Salary:" +calc_salary());
    }
}
class part_time extends employe{
    double hours;
    double rate;
    String type1;
    part_time(String name1,double hours,double rate,String type1){
        super(name1);
        this.hours = hours;
        this.rate = rate;
        this.type1 = type1;
    }
    @Override
    double calc_salary(){
        return hours * rate;
    }
    void display(){
        System.out.println("Employee Name:" +name);
        System.out.println("Employee Type:" +type1);
        System.out.println("Total Salary:" +calc_salary());
    }
}
public class employes{
    public static void main(String[] arg){
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        String type = sc.nextLine();
        double salary = sc.nextDouble();
        double bonus = sc.nextDouble();
        String name1 = sc.next();
        double hours = sc.nextDouble();
        sc.nextLine();
        String type1 = sc.nextLine();
        double rate = sc.nextDouble();
        full_time f = new full_time(name,salary,bonus,type);
        f.calc_salary();
        f.display();
        part_time p = new part_time(name1,hours,rate,type1);
        p.calc_salary();
        p.display();
    }
}