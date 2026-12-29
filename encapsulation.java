class encapsulation{
    //private variable - data hiding
    private double balance;
    //method  to deposit money
    public void deposit(double amount){
        if(amount > 0){
            balance = balance +amount;
            System.out.println("Amount deposited:" + amount);
        } else{
            System.out.println("Invalid Amount");
        }
    }
    public void withdraw(double amount){
        if(amount > 0 && amount<= balance){
            System.out.println("Withdrawl Amount:" + amount);
        } else{
            System.out.println("Insufficient Amount");
        }
    }
    public void display(){
        System.out.println("Balance:" + balance);
    }
    public static void main(String[] args){
        encapsulation s1 = new encapsulation();
        s1.deposit(5000);
        s1.withdraw(6000);

        s1.display();
    }
}