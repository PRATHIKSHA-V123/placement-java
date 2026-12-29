class constructor{
    String name;
    int age;
    constructor(String n,int a){
        name = n;
        age = a;
    }
    void display(){
        System.out.println("Student name:"+name);
        System.out.println("Student age:"+age);
    }
    public static void main(String[] arg){
    constructor s1 = new constructor("ABC",20);
    constructor s2 = new constructor("XXYZ",19);
    s1.display();
    s2.display();
    }
}