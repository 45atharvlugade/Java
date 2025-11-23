// Write a program to print your name, roll number, and department in a formatted way using printf()


public class Question3{
       public static void main(String... args){
          String name     =  "Atharv";
          int    rollno   =  14;
          double percentage      =  7.9;

          String message=String.format("Name\t:%s,\nrollNo.\t:%d,\nperc\t:%f",name,rollno,percentage);
          System.out.print(message);      
       }
}