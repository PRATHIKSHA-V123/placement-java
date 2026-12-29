class constructors{
    String name;
    int age;
    String dept;

    constructors(){
        name = "unknown";
        age = 0;
        dept = "not assigned";
    }

    constructors(String n){
        name = n;
        age = 19;
        dept = "CSE";
    }

    constructors(String n,int a){
        name = n;
        age = a;
        dept = "CSE";
    }

    constructors(String n,int a,String d){
        name = n;
        age = a;
        dept = d;
    }
    void display(){
    System.out.println("Name:" + " " + name);
    System.out.println("Age:" + " " + age);
    System.out.println("Dept:" + " " + dept);
    }
    public static void main(String[] args){
        constructors s1 = new constructors();
        constructors s2 = new constructors("Prathi");
        constructors s3 = new constructors("Divi",20);
        constructors s4 = new constructors("Archu",19,"CSE");
        s1.display();
        s2.display();
        s3.display();
        s4.display();
    }
}