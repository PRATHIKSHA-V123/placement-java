class Payment{
    void pay(String mode,double amt){
        System.out.println("amount "+amt+" paid via "+mode);
    }
}
class UPIPayment extends Payment{
    @Override
    void pay(String mode,double amt){
        System.out.println("Amount "+amt+" Paid through UPI ");
    }
}
class method_overriding{
    public static void main(String[] args) {
        Payment p=new UPIPayment();  //DYNAMIC DISPATCH
        p.pay("upi",6000);
    }
}
