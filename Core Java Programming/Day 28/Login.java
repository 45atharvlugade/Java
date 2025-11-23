/**
Take username and password from user. If they match predefined values, print “Login Successful”, else “Invalid Credentials”.

*/
import java.util.Scanner;
class Login{
      public static Scanner scan = new Scanner(System.in);
      public static void main(String[] args){
             String username="atharv05";
             String password="Atharv123";
 
             count=3;
             System.out.println("Enter Your User name");
             String username=scan.next();
             while (true){
                    if(count==0)
                        break;
                    System.out.println("Enter Your Password");
                    count--;

             } 
      }
}