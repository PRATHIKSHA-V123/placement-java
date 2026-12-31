import java.util.*;
class map{
    public static void main(String[] arg){
        Map<Integer, String> students = new HashMap<>();
        students.put(101,"Abi");
        students.put(102,"Divya");
        students.put(103,"Suprith");
        students.put(104,"Praveena");
        students.put(105,"Yaamini");

        System.out.println("Display all Student records");
        for(Map.Entry<Integer,String> entry : students.entrySet()){
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
        System.out.println(students.get(102));
        System.out.println(students.containsKey(103));
        students.put(101,"Tari");
        System.out.println(students.get(103));

        

    }
}