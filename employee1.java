import java.util.Scanner;
class employee1{
    String name;
    int employeeId;
    double salary;
    employee1(String name, int employeeId, double salary){
        this.name = name;
        this.employeeId = employeeId;
        this.salary = salary;
    }
}
class manager extends employee1{
    double bonus;
    manager(String name, int employeeId, double salary, double bonus){
        super(name, employeeId, salary);
        this.bonus = bonus;
    }
    double calculateTotalSalary(){
        return salary + bonus;
    }
    void displaydetails(){
        System.out.println("Employee Name:" + name);
        System.out.println("Employee ID:" + employeeId);
        System.out.println("Basic Salary:" + (int) salary);
        System.out.println("Bonus:" + (int)bonus);
        System.out.println("Total Salary:" + (int)calculateTotalSalary());
    }
}
class employees{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        int employeeId = sc.nextInt();
        double salary = sc.nextDouble();
        double bonus = sc.nextDouble();
        manager m = new manager(name,employeeId,salary,bonus);
        m.displaydetails();
        sc.close();
    }
}