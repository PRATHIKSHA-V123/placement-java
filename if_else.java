import java.util.Scanner;
class if_else{
    public static void main(String[] arg){

        Scanner sc=new Scanner(System.in);

        System.out.print("Enter a num:");
        int num = sc.nextInt();

        if(num>0){
            System.out.println("The given num is positive.");
        } else {
            System.out.println("The given num is negative.");
        }
        sc.close();
    }
}