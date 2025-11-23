import java.util.Scanner;
class scannerClass{
      public static void main(String... args){
        
              Scanner scan	=	new	Scanner(System.in);
	      int	 i	=	scan.nextInt();	
	      double 	 d	= 	scan.nextDouble();
	      long 	 l	=	scan.nextLong();

              System.out.println(i+d+l);              
      }
}