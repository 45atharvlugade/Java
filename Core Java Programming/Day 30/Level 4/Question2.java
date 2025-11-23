/**
Can you assign a value to a variable after printing it? Explain with a small Java snippet.
*/
import java.util.Scanner;
class Question2{
      public static void main(String... args){
             Scanner scan = new Scanner(System.in);
             int a =10;
             System.out.println(a);
             System.out.print("Enter the Further Changing value of the a ");
             a=scan.nextInt();
             System.out.println(a);
      }  
}