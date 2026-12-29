class hierarchical{
    void display(){
        System.out.println("Contains more operators");
    }
}
class Add extends hierarchical{
    void display1(){
        System.out.println("Adds the numbers");
    }
}
class Sub extends hierarchical{
    void display2(){
        System.out.println("Subracts the numbers");
    }
}
class inheritance3{
    public static void main(String[] arg){
        Add s1 = new Add();
        Sub s2 = new Sub();
        s1.display();
        s1.display1();
        s2.display2();
    }
}