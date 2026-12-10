import java.util.Scanner;
public class practice_nested_if{
    public static void main(String[] arg){

        Scanner sc=new Scanner(System.in);

        System.out.print("Enter you age:");
        int age=sc.nextInt();
        sc.nextLine();
        System.out.print("enter the citizenship_status:");
        String citizenship_status=sc.nextLine();
       

        if(age>=18){
            System.out.println("Major.");
            if(citizenship_status.equals("yes")){
                System.out.println("Eligible to vote");
            } else {
                System.out.println("Not eligible to vote.");
            }
        } else {
            System.out.println("minor.");
        }
        sc.close();
    }
}