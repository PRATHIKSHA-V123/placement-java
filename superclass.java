class superclass{
    void display(){
        System.out.println("This is parent class");
    }
}
class child extends superclass{
    void display(){
        System.out.println("This is child class");
    }
    void show(){
        display();
        super.display();
    }
}
class super_class{
    public static void main(String[] arg){
        child c = new child();
        c.show();
    }
}