class practice10{
    String name;
    int age;
    double salary;
   
    void display(String name,int age,double salary){
        System.out.println(name);
        System.out.println(age);
        System.out.println(salary);
    }
}
class developer extends practice10{

}
class manager extends practice10{

}
class inheritance{
    public static void main(String[] arg){
        developer d = new developer();
        manager m = new manager();
        d.display("Prathi",20,50000);
        m.display("Praveena",21,450000);
    }
}