import java.util.Scanner;
class scanner{
    public static void main (String[] arg){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your nmae:");
        String name=sc.nextLine();

        System.out.print("Enter your age:");
        int age=sc.nextInt();

        System.out.print("Enter your mark:");
        int mark=sc.nextInt();
        sc.nextLine();

        System.out.print("Enter your fav_subject:");
        String fav_subject=sc.nextLine();


        System.out.println("name:" +name);
        System.out.println("age:" +age);
        System.out.println("mark:" +mark);
        System.out.println("fav_subject:" +fav_subject);
        sc.close();

    }
}