public class salary {
    String name1 = "sara";
    String name2="thanu";
    int[] salary = {2000,5000};
    
    void employee(){
        System.out.println("Employee1:"+name1);
        System.out.println("Employee2:"+name2);             
    }
    void salary(){        
        int max = 0;
        for(int i=0;i<2;i++){
            if(salary[i] > max){
                max = salary[i];
            }
        }       
        System.out.println("Maximum salary:"+max);
    }
    public static void main(String[] args){      
        salary s1 = new salary();
        s1.employee();       
        s1.salary();
    
    }
    
}