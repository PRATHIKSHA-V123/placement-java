class multilevel{
    void display(){
        System.out.println("root");
    }
}
class A extends multilevel{
    void display1(){
        System.out.println("Flower");
    }
}
class B extends A{
    void display2(){
        System.out.println("Fruit");
    }
}
class inheritance1{
    public static void main(String[] arg){
        B s1 = new B();
        s1.display();
        s1.display1();
        s1.display2();
    }
}