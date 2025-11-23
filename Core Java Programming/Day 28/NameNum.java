import java.util.Scanner;
class NameNum{
      public static void main(String... args){
             Scanner scan = new Scanner(System.in);

	     System.out.print("Enter You First Name \t:\t");
             String	name	=	scan.next();
             System.out.print("Enter Your Age \t\t:\t");
             int	age	=	scan.nextInt();
             System.out.print("Hello "+name+" your age is : "+age); 
      }
}