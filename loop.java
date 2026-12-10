public class loop{
    public static void main(String[] arg){
        int i=1;
        while(i<=5){
            System.out.println("Hello World");
            i++;
        }

        int n=1;
        while(n<=20){
            if(n%2==0){
                System.out.print(n+" ");
            } n++;
        }

        int num=1;
        int sum=0;
        while(num<=5){
            sum+=num;
            num++;
        }
        System.out.println("\n" +sum);
    }
}