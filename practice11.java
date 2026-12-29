class practice11{
    void calc_total(int a,int b){
        int tot = a + b;
        double avg = tot/2.0;
        System.out.println("Total:" +tot);
        System.out.println("Average:" +avg);
    }
    void calc_total(int a,int b, int c){
        int tot = a + b + c;
        double avg = tot/3.0;
        System.out.println("Total:"+tot);
        System.out.println("Average:"+avg);
    }
    void calc_total(double a,double b){
        double tot = a + b;
        double avg = tot/2.0;
        System.out.println("Total:"+tot);
        System.out.println("Average:"+avg);
    }
    public static void main(String[] arg){
        practice11 s1 = new practice11();
        s1.calc_total(10,20);
        s1.calc_total(10,20,30);
        s1.calc_total(10.9,20.5);
    }
}