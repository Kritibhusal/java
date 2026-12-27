import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        // this is single comment
        /*
        this is multiple
        line comment
         */
        //this is my first java project
      System.out.println("hello");
      System.out.println("world");

      //DAY 2
      /*variables: a reusable container for a value.
      primitive: simple value stored directly in memory(stack). int,double,char,boolean
      reference: memory address(stack) that points to the (heap). string,array,object
       */
        /*steps to create a variable
        1. declaration
        2. assignment
         */
        /*int age = 20;
        double price = 255.98;
        char currency ='$';
        boolean isStudent = true;
        System.out.println("the age is " + age);
        System.out.println("$" + price);
        System.out.println(currency);
        System.out.println("are we student: "+isStudent);
        //if else
        if(isStudent){
            System.out.println("you are a student");
        }else{
            System.out.println("you are not a student");
        }

        /*DAY 3 TAKE INPIUT FROM USER

        String name = "kriti bhusal";
        System.out.println("Hello, " + name);
        Scanner scanner = new Scanner(System.in);
        System.out.print("enter your name: ");
        String name = scanner.nextLine();
        System.out.println("your name is " + name);

        System.out.println("enter your age: ");
        int age = scanner.nextInt();
        System.out.println("your age is " + age);
        scanner.close(); */


        Scanner scanner = new Scanner(System.in);
        System.out.println("enter length: ");
        float length = scanner.nextFloat();
        System.out.println("enter breadth: ");
        float breadth = scanner.nextFloat();
        float area = length * breadth;
       System.out.println("area of rectangle is " + area);
        scanner.close();


    }
}
