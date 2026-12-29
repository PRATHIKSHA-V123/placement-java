/*
class error{
    public static void main(String[] arg){
        try{
            int a = 23;
            int b = 0;
            int result = a / b;
            System.out.println(result);         
        } catch(ArithmeticException e){
            System.out.println("Cannot divide by Zero");
        }
    }
} 

import java.io.*;
class error{
    public static void main(String[] arg){
        try{
            FileReader file = new FileReader("file.txt");
            System.out.println("File Opened");
        } catch(IOException e){
            System.out.println("File not found");
        }
    }
} 

                                          // DOUBLE CATCH
class error{
    public static void main(String[] arg){
        int[] numbers = {10, 20, 30};
        try{
            int result = 20 / 0;
        } catch(ArithmeticException e){
            System.out.println("Cannot be divided");
        }
        try{
            System.out.println(numbers[5]);
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Invalid Array Index");
        }
    }
} 

                                                 //NESTED TRY
class error{
    public static void main(String[] arg){
        int totalamount = 5000;
        int quantity = 0;
        try{
            System.out.println("Oder process Started");
            try{
                int priceperitem = totalamount / quantity;
                System.out.println("Price for item:" + priceperitem);
            }
            catch(ArithmeticException e){
                System.out.println("Quantity cannot be Zero");
            }
            System.out.println("Order details checked");
            int[] orderID = {101, 102, 103};
            System.out.println("Order Id :" + orderID[3]);
        } catch(Exception e){
            System.out.println("Unable to process the order");
        } System.out.println("Application closed");
    }
}  
                                              // PRACTICE                                              
import java.util.Scanner;
import java.util.InputMismatchException;
class error{
    public static void main(String[] arg){
        Scanner sc = new Scanner(System.in);
        try{
            System.out.println("Enter the Employee ID:");
            int emp_ID = sc.nextInt();
            try{
                System.out.println("Enter the salary:");
                double salary = sc.nextDouble();
                System.out.println("Enter the bonus:");
                double bonus = sc.nextDouble();
                double total_salary = salary + bonus;
                System.out.println("Total Salary:" + total_salary);
            } catch(InputMismatchException e){
                System.out.println("Invalid input type");
            }
        } catch(Exception e){
            System.out.println("Invalid input type");
        }
    }
} 
                                          //BALANCE
import java.util.Scanner;
class error{
    public static void main(String[] arg){
        Scanner sc = new Scanner (System.in);
        try{
        System.out.println("Enter your balance:");
            double balance = sc.nextDouble();
            if(balance < 0){
                throw new IllegalArgumentException("Balance Not valid");
            }
            System.out.println("Enter your withdrawl amount:");
            double withdraw_amount = sc.nextDouble();
            if((withdraw_amount > balance) || (withdraw_amount <= 0)){
                throw new IllegalArgumentException("Invalid Amount");
            } else{
                System.out.println("Remaining Balance:" + (balance - withdraw_amount));
            }
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }
}
                                                   // PASSWORD CHECKING
import java.util.Scanner;
class error{
    public static void main(String[] arg){
        Scanner sc = new Scanner(System.in);
        try{
            System.out.println("Enter your password:");
            String password = sc.next();
            if(password.length() < 8){
                throw new IllegalArgumentException("Password must contain 8 characters");
            }else{
                System.out.println("Password is correct");
            }
        } catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }
}
                                                         //PRODUCT 
import java.util.Scanner;
class error{
    public static void main(String[] arg){
        Scanner sc = new Scanner(System.in);
        try{
            System.out.println("Enter Number of Quantity:");
            int quantity = sc.nextInt();
            if(quantity <= 0){
                throw new IllegalArgumentException("Invalid Quantity");
            } else{
                System.out.println("Total price:" + (100 * quantity));
            }
        } catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }
} 
                                          // TRY USING METHODS
import java.util.Scanner;
class error{
    static void checkage(int age) throws Exception{
        if(age < 18){
            throw new Exception("Not Eligible");
        }
        System.out.println("Eligible for Registration");
    }
    public static void main(String[] arg){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your age:");
        int age = sc.nextInt();
        try{
            checkage(age);
        } catch(Exception e){
            System.out.println("Error");
        }
        sc.close();
    }
} 
                                               // ARITHMETIC EXCEPTION USING METHODS
import java.util.Scanner;
class error{
    static void divide(int a, int b)throws Exception{
        if(b == 0){
            throw new Exception("Cannot be Divided");
        }
        System.out.println("The value is:" + (a / b));
    }
    public static void main(String[] arg){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of a:");
        int a = sc.nextInt();
        System.out.println("Enter number of b:");
        int b = sc.nextInt();
        try{
            divide(a, b);
        } catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
} 
                                                 // CREATING EXCEPTION
import java.util.Scanner;
class InsufficientBalance extends Exception{
    InsufficientBalance(String message){
        super(message);
    }
}
public class error{
    static void checkbalance(double balance, double withdraw_amount)throws InsufficientBalance{
        if((withdraw_amount > balance) || (withdraw_amount <= 0)){
            throw new InsufficientBalance("Enter Valid Amount");
        } else {
            System.out.println("Remaining Amount:" + (balance - withdraw_amount));
        }
    }
    public static void main(String[] arg){
        Scanner sc = new Scanner(System.in);
        try{
            System.out.println("Enter the balance Amount:");
            double balance = sc.nextDouble();
            if(balance < 0){
            throw new InsufficientBalance("Invalid Amount");
        }
        System.out.println("Enter the withdrawl amount:");
        double withdraw_amount = sc.nextDouble();
            checkbalance(balance,withdraw_amount);
        } catch (InsufficientBalance e){
            System.out.println(e.getMessage());
        }
    }
} */
                                                     //MARKS
import java.util.Scanner;
class InsufficientMarks extends Exception{
    InsufficientMarks(String message){
        super(message);
    }
}
public class error{
    static void checkmarks(int marks)throws InsufficientMarks{
        if((marks < 0) || (marks > 100)){
            throw new InsufficientMarks("Enter valid Mark");
        } else if (marks > 35){
            System.out.println("You are Passed");
        } else{
            System.out.println("Fail");
        }
    }
    public static void main(String[] arg){
        Scanner sc = new Scanner(System.in);
        try{
            System.out.println("Enter your Mark:");
            int marks = sc.nextInt();
            checkmarks(marks);
        } catch(InsufficientMarks e){
            System.out.println(e.getMessage());
        }
    }
}
        