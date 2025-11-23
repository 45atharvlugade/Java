/**
3. Read name & age
Ask the user for name and age using BufferedReader, then print a formatted message:
Hello <name>, you are <age> years old.
*/
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

class Info{
       public static void main(String[] args)throws IOException{
              BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
              
              System.out.print("Enter Your Name");
              String name 	= br.readLine();
              System.out.print("Enter the Age ");
              int age 		= Integer.parseInt(br.readLine());
            
              System.out.printf("Helo %s \n You are %d year Old ",name,age);
              
              
       }
} 