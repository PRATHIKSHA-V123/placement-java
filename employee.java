class employee{
    void calc_bonus(double salary){
        System.out.println("Salary:" + salary);
    }
}
class manager extends employee{
    @Override
    void calc_bonus(double salary){
        double bonus = salary * 0.15;
        salary = salary + bonus;
        System.out.println("Total salary:" + salary);
        System.out.println("Bonus:" + bonus);
    }
}
class bonus{
    public static void main(String[] arg){
        manager s1 = new manager();
        s1.calc_bonus(5000);
    }
}