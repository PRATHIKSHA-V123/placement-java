import java.util.*;
class stack{
    public static void main(String[] args) {
        Stack <Integer> numbers=new Stack<>();
        numbers.push(80);
        numbers.push(90);
        numbers.push(78);
        numbers.push(69);
        numbers.push(99);
        System.out.println("Searching 69: "+numbers.search(69));
        int n=numbers.peek();
        System.out.println("Index of element to be popped: "+numbers.search(n));
        System.out.println("the popped element is: "+numbers.pop());
        System.out.println("The final stack: "+numbers);
    }
}