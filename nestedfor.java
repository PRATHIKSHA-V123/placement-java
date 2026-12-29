class nestedfor {
    public static void main(String[] arg){
        for(int i=1;i<=3;i++){
            for(int j=1;j<=3;j++){
                System.out.print(j+" ");
            }System.out.println();
        }
        
        for(int i =1;i<=5;i++){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
                     //number pattern
        for(int m=5;m>=1;m--){
            for(int n=1;n<=m;n++){
                System.out.print(n +" ");
            }
            System.out.println();
        }

        for(int p=1;p<=5;p++){
            for(int q=1;q<=5-p;q++){
                System.out.print(" ");
            }
            for(int r=1;r<=2*p-1;r++){
                System.out.print("*");
            }
            System.out.println();
        }
        for(int p=4;p>=1;p--){
            for(int q=1;q<=5-p;q++){
                System.out.print(" ");
            }
            for(int r=1;r<=2*p-1;r++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
