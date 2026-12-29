class vehicle2{
    void sound(){
        System.out.println("Vehicle");
    }
}
class bike extends vehicle2{
    @Override
    void sound(){
        System.out.println("The vehicle is Bike");
    }
}
class car extends vehicle2{
    @Override
    void sound(){
        System.out.println("The vehicle is Car");
    }
}
class bus extends vehicle2{
    @Override
    void sound(){
        System.out.println("The vehicle is Bus");
    }
}
class overriding{
    public static void main(String[] arg){
        bus s1 = new bus();
        s1.sound();
        vehicle2 s2 = new vehicle2();
        s2.sound();
        
    }
}