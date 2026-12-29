import java.util.Scanner;
class prime{
    public static void main(String[] arg){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number:");
        int num = sc.nextInt();
        int i;
        if(num<=1){
            System.out.println(num +"Not a Prime Number");
        } else{
            for(i=2;i<=num/2;i++){
                if(num%i==0){
                    System.out.println(num  + " Not a Prime Number");
                break;}
            }
            if(i >num/2){
                System.out.println(num  + " It is a Prime Number");

            }
        }
        System.out.println("Enter a number : ");
        int number= sc.nextInt();
        int original=number;
        int digit,count=0,sum=0;
        int temp=number;
        while(original!=0){
            original/=10;
            count++;
        }
        while(temp!=0){
            digit=temp%10;
            sum+=Math.pow(digit,count);
            temp/=10;
        }
        if(sum!=number || number <0){
            System.out.println("it is not an armstrong number");
        }
        else{
            System.out.println("it is an armstrong number");
        }
    }
}