/*
import java.util.*;
class collections{
    public static void main(String[] arg){
        ArrayList <Integer> marks = new ArrayList<>();
        marks.add(10);
        marks.add(20);
        marks.add(30);
        System.out.println("The marks of students:" + marks);
        System.out.println("Total students count:" + marks.size());
    }
} 
                                   //CITIES
class collections{
    public static void main(String[] arg){
        ArrayList <String> cities = new ArrayList<>();
        cities.add("Coimbatore");
        cities.add("Kerala");
        cities.add("Bangalore");
        System.out.println("Cities:" + cities);
        System.out.println("Cities:" + cities.size());
    }
} 
                                             // COMMANDS
import java.util.*;
class collections{
    public static void main(String[] arg){
        List <String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");
        fruits.add("Mango");
        fruits.add("Grapes");
        fruits.add("Strawberry");
        System.out.println("Fruits are:" + fruits);
        fruits.set(1,"cherry");
        System.out.println("Fruits after updating 2nd item:" + fruits);
        fruits.contains("Mango");
        System.out.println(fruits.contains("Mango"));
        fruits.remove(4);
        System.out.println("After Updating:" + fruits);
    }
}
                                          //SALARIES
import java.util.*;
class collections{
    public static void main(String[] arg){
        ArrayList<Double>salary = new ArrayList<>();
        System.out.println("Enter 5 Salaries:");
        for(int i = 0;i < 5;i++){
            Scanner sc = new Scanner(System.in);
            salary.add(sc.nextDouble());
        }
        System.out.println("Salaries:" + salary);
        salary.set(2,1500.0);
        System.out.println("After update:" + salary);
        salary.contains(25000);
        System.out.println(salary.contains(25000));
    }
} 
                                           // STORING INT IN SEPARATE ARRAY
import java.util.*;
class collections{
    public static void main(String[] arg){

        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();

        String[]numbers = input.split(" ");
        List<Integer>valid = new ArrayList<>();
        boolean hasInvalidInput = false;

        for(String num : numbers){
            try{
                valid.add(Integer.parseInt(num));
            } catch (NumberFormatException e){
                hasInvalidInput = true;
            }
        }

        if(valid.isEmpty()){
            System.out.println("No valid Integers");
        } else{
            double sum = 0;
            for(int n : valid){
                sum +=n;
            }
            double average = sum / valid.size();
            System.out.println("Valid Integers:" + valid);
            System.out.println("Sum:" + sum);
            System.out.println("Average:" + average);
        }
    }
}  */
                                                        