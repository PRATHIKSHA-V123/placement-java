class classes{
    private int marks = 90;

    public void setmarks(){
        marks = 100;
    }
    public void displayMarks(){
        System.out.println("Student mark:" + marks);
    }
}
class Main{
    public static void main(String[] arg){
        classes s1 = new classes();
        s1.displayMarks();
    }
}