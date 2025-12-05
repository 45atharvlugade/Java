
/**
 This program describe the use of the if-else-if ladder
*/
import java.util.Scanner;
class lader{
      public static void main(String... args){
      
               Scanner scan = new Scanner(System.in);
    
               System.out.println("Enter the Number ");
               int num = scan.nextInt();

               if(num%2==0){
                     System.out.println("Number is Divisble by 2"); 
                }else if(num%3==0){
                      System.out.println("Number is divided by 3");
                }else if(num%7==0){
                      System.out.println("Number is divided by 7");
                }else{
                      System.out.println("Number is divided by on 1");
                }

      }
}