import java.util.*;
/*                                      //HASHSET
class Hashset{
    public static void main(String[] args){
        HashSet<Integer> number = new HashSet<>();
        number.add(10);
        number.add(20);
        number.add(10);
        number.add(20);
        number.add(30);
        number.add(40);
        System.out.println(number);
        System.out.println(number.size());
    }
} 
                                //LINKED HASHSET
class Hashset{
    public static void main(String[] arg){
        LinkedHashSet<String>Course = new LinkedHashSet<>();
        Course.add("AI");
        Course.add("C");
        Course.add("AI");
        Course.add("PYTHON");
        Course.add("C");
        System.out.println(Course);
        System.out.println("Contains AI:" +  Course.contains("AI"));
        Course.remove("C");
        System.out.println("After Removing a Course:" + Course);
        System.out.println("Total Number Of Courses:" + Course.size());
    }
} */
                                           //TREE HASHSET
class Hashset{
    public static void main(String[] arg){
        TreeSet<String>movies = new TreeSet<>();
        movies.add("Hi Naana");
        movies.add("Theri");
        movies.add("Raadhe Shyam");
        movies.add("Saaga");
        movies.add("Raangi");
        movies.add("Thani Oruvan");
        System.out.println(movies);
        System.out.println("Contains :" +  movies.contains("Dhorothy"));
        movies.remove("Raangi");
        System.out.println("After Removing a movies:" + movies);
        System.out.println("Total Number Of movies:" + movies.size());
    }
}
                            
                                   