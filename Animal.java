abstract class Animal{
    abstract void sound();
}
class dog extends Animal{
    @Override
    void sound(){
        System.out.println("Dog barks");
    }
}
class cat extends Animal{
    @Override
    void sound(){
        System.out.println("cat meows");
    }
}
class abstractmethod{
    public static void main(String[] arg){
        dog d = new dog();
        cat c = new cat();
        d.sound();
        c.sound();
    }
}