c abstract class Payments {
    double amount;

    // Parent class constructor
    Payments(double amount) {
        this.amount = amount;
    }

    // Abstract method
    abstract void makePayment();
}

class UPI_payment extends Payments {

    // Child class constructor
    UPI_payment(double amount) {
        super(amount);
    }

    // Method overriding
    @Override
    void makePayment() {
        System.out.println("Payment of Rs." + amount + " by UPI Payment");
    }
}

class credit_card extends Payments {

    credit_card(double amount) {
        super(amount);
    }

    @Override
    void makePayment() {
        System.out.println("Payment of Rs." + amount + " by Credit Card");
    }
}

class net_banking extends Payments {

    net_banking(double amount) {
        super(amount);
    }

    @Override
    void makePayment() {
        System.out.println("Payment of Rs." + amount + " by Net Banking");
    }
}

class onlinepayment {
    public static void main(String[] args) {

        Payments p;

        p = new UPI_payment(1000);
        p.makePayment();

        p = new credit_card(2000);
        p.makePayment();

        p = new net_banking(3000);
        p.makePayment();
    }
}
