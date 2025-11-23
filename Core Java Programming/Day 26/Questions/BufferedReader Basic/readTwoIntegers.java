/**
2. Read two numbers
Take two integers from user input (using readLine()), convert them, and print their sum.

*/
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

class readTwoIntegers{
      public static void main(String... args) throws IOException{
             BufferedReader br	=   new BufferedReader(new InputStreamReader(System.in));
             System.out.print("Enter the Number 1 ---> ");
             int a = Integer.parseInt(br.readLine());
             System.out.print("Enter the Number 2 ---> ");
             int b = Integer.parseInt(br.readLine());

             System.out.print(a+b);
      }
} 