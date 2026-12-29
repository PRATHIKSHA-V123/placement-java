public class student{
    String name;
    int roll_num;
    int mark;
    void student_details(){
        System.out.println("Student Name:" + name);
        System.out.println("Student Roll_Number:" + roll_num);
        System.out.println("Student Mark:" + mark);
    } 
    public static void main(String[] arg){
        student s1 = new student();
        s1.name = "Prathi";
        s1.roll_num = 101;
        s1.mark = 98;
        s1.student_details();
    }


}