interface study{
    abstract void study();
}
interface work{
    abstract void work();
}

class student implements study,work{
    public void study(){
        System.out.println("Studey Well!");
    }
    public void work(){
        System.out.println("Work Properly!");
    }
    
}
class employee implements work{
    public void work(){
        System.out.println("Work Properly!");
    }
    public static void main(String[] args){
        student s1 = new student();
        employee s2 = new employee();
        s1.study();
        s1.work();
        s2.work();
    }
}
