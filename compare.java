import java.util.*;
class student implements Comparable<student>{
    int id;
    String name;
    int marks;

    student(int id, String name, int marks){
        this.id = id;
        this.name = name;
        this. marks = marks;
    }
    public int compareTo(student s){
        return this.marks - s.marks;
    }
}

class compare{
    public static void main(String[] arg){
        ArrayList<student> students = new ArrayList<>();
        students.add(new student(101,"Abi",85));
        students.add(new student(102,"Divi",90));
        students.add(new student(103,"Supri",60));
        students.add(new student(104,"Praveena",54));

        Collections.sort(students);

        System.out.println("Students sorted by marks:");
        for(student s : students){
            System.out.println(s.id + " " + s.name + " " + s.marks);
        }

    }
}