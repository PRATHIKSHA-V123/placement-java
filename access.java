class access{
    private int salary = 300000;
    int age = 20;
    protected String dept = "IT";
    public String name  = "XYz"; 
    void display(){
    System.out.println("Salary:" + salary);
    System.out.println("Name:" + name);
    System.out.println("Age:" + age);
    System.out.println("Dept:" + dept);
    }
}
class Main{
    public static void main(String[] arg){
        access s1 = new access();
        s1.display();
        System.out.println("Name:" + s1.name);
        System.out.println("Age:" + s1.age);
        System.out.println("Dept:" + s1.dept);
    }
}
