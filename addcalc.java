class addCalc{
    int add(int a,int b){
        return a+b;
    }
    int add(int a,int b, int c){
        return a+b+c;
    }
    double add(double a,double b){
        return a+b;
    }
    double add(int a,double b){
        return a+b;
    }
    double add(double a,int b){
        return a+b;
    }
}
class method_overloading{
    public static void main(String[] args) {
        addCalc a1=new addCalc();
        System.out.println(a1.add(10,20));
        System.out.println(a1.add(102.3,453.5));
        System.out.println(a1.add(23,65,789));
        System.out.println(a1.add(454,457.6));
        System.out.println(a1.add(347.43,765));
    }
}
