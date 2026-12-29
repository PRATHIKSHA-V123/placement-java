import java.util.Scanner;
class dec10{
    public static void main(String[] arg){
        int i=1;
        do{
            System.out.println(i);
            i++;
        } while(i<=5);
                      //printing in reverse
        int n=20;
        do{
            System.out.println(n);
            n--;
        }while(n>=1);
                                   // settings menu
        Scanner sc=new Scanner(System.in);
        int choice;
        do{
            System.out.println("settings");
            System.out.println("about");
            System.out.println("home");
            System.out.println("profile");
            System.out.println("security");
            System.out.println("exit");
            System.out.println("Enter choice:");
            choice=sc.nextInt();
        } while(choice==5);
            System.out.println("Exited");
                       //for loop
            
            int number=5;
            int fact=1;
            for(int num = 1;num<=number;num++){
                fact=fact*num;
            }
            System.out.println(fact);

            for(int c=1;c<=5;c++){
                if(c==2)  continue;
                    System.out.println(c);
            }
    }
}