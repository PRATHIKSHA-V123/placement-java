class constructor1{
    String name = "Prathi";
    void display(){
        System.out.println(name);
    }
    void show(constructor1 n){
        n.display();
    }
    void callDisplay(){
        show(this);
    }
}
public class Main{
    public static void main(String[] arg){
        constructor1 s1 = new constructor1();
        s1.callDisplay();

    }
}