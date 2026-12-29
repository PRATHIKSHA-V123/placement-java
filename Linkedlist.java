import java.util.*;
class Linkedlist{
    public static void  main(String[] arg){

        LinkedList<String>movies = new LinkedList<>();
        for(int i = 0; i < 5; i++){
            Scanner sc = new Scanner(System.in);
            movies.add(sc.nextLine());
        }
    System.out.println("Movies:" + movies);

    movies.addFirst("12th Fail");
    System.out.println("After updating First:" + movies);
    movies.addLast("Hi Naana");
    System.out.println("After updating Last:" + movies);
    movies.peek();
    System.out.println("peek:" + movies);
    movies.poll();
    System.out.println("Poll" + movies);
    movies.remove(2);
    System.out.println("After removing a Movie:" + movies);
    System.out.println("Contains Of " + movies.contains("leo"));
    System.out.println("Number Of Movies:" + movies.size());
    System.out.println("Overall:" + movies);
    }
}