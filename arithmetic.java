class arithmetic{
    public static void main(String[] arg){
        int a =20;
        int b=10;
        int add=a+b;
        int sub=a-b;
        int mul=a*b;
        int div=a/b;
        int mod=a%b;
        int floor=a/b;
        long exp =(long) Math.pow(a,b);
        System.out.printf("add:%d\nsub:%d\nmul:%d\ndiv:%d\nmod:%d\nfloor:%d\nexp:%d",add,sub,mul,div,mod,floor,exp);
    }
}