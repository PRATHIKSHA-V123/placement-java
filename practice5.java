import java.util.Scanner;
public class practice5{
    public static void main(String[] arg){
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter the purchase_amount:");
        int purchase_amount=sc.nextInt();
        sc.nextLine();

        System.out.print("Enter the membership_status:");
        String membership_status=sc.nextLine();

        if(purchase_amount>=5000){
            if(membership_status.equals("premium")){
                double dis_amo=purchase_amount*20/100;
                System.out.println("discounted_amount:" +dis_amo);
                double pay_amount=purchase_amount-dis_amo;
                System.out.println("Total amount to be paid:" +pay_amount);
            } else {
                double reg_dis=purchase_amount*10/100;
                System.out.println("discounted_amount:" +reg_dis);
                double to_pay=purchase_amount-reg_dis;
                System.out.println("Total amount to be paid:" +to_pay);
            }
        } else {
            if(purchase_amount>=2000){
                double a=purchase_amount*5/100;
                System.out.println("discounted_amount:" +a);
                double to_be_paid=purchase_amount-a;
                System.out.println("Total amount to be paid:" +to_be_paid);
            } else {
                System.out.println("No discount");
            }
        }
    }
}