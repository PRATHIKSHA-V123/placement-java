import java.util.*;
class student{
    int id;
    String name;
    int marks;

    student(int id, String name, int marks){
        this.id = id;
        this.name = name;
        this. marks = marks;
    }
}
class Namecomparator implements Comparator<student>{
    public int compare(student s1,student s2){
        return s1.name.compareTo(s2.name);
    }
}

class comparator{
    public static void main(String[] arg){
        ArrayList<student> students = new ArrayList<>();
        students.add(new student(101,"Abi",85));
        students.add(new student(102,"Divi",90));
        students.add(new student(103,"Supri",60));
        students.add(new student(104,"Praveena",54));

        Collections.sort(students, new Namecomparator());

        System.out.println("Students sorted by Names:");
        for(student s : students){
            System.out.println(s.id + " " + s.name + " " + s.marks);
        }
    }
}