/**
4. Even or Odd
Accept one integer and check whether it’s even or odd.

*/

class evenOdd{
      public static void main(String[] args){
             int a = Integer.parseInt(args[0]);
             if (a%2==0){
                        System.out.print("Even");
             }
             else{ 
                        System.out.print("Odd");
             }
               
       }
}