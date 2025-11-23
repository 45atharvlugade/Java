/**
Swap these values manually using ONLY assignment (no arithmetic):

 int a = 10;
int b = 20;
*/

class Question1{
     public static void main(String... args){
      int a=10;
      int b=20;
      int temp = a ;
      
      a=b;
      b=temp;
       
      System.out.println("A : "+a);
      System.out.print("B : "+b);

     }
}
