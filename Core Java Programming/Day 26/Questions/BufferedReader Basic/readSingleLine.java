/**
1. Read a single line

Write a program that uses BufferedReader to read one line and print it.

*/
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
class readSingleLine{
      public static void main(String[] args) throws IOException {
             BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
 
             String line=br.readLine();
             System.out.println(line);
             
      }
}