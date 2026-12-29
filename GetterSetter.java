class GetterSetter{
    private String name;
    private int marks;

    //setter method for name
    public void setName(String name){
        this.name = name;
    }
    //getter method for name
    public String getName(){
        return name;
    }
    //setter method for marks
    public void setMarks(int marks){
        if(marks > 0 && marks <= 100){
            this.marks = marks;
        } else{
            System.out.println("Invalid Marks");
        }
    }
    public int getMarks(){
        return marks;
    }
    public static void main(String[] arg){
        GetterSetter s1 = new GetterSetter();
        s1.setName("Supritha");
        s1.setMarks(90);
        System.out.println("Name:" +s1.getName());
        System.out.println("Marks:" + s1.getMarks());
    }
}