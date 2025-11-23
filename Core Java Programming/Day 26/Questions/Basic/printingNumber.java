/**
 1. Sum of two numbers
                     Write a program that takes two integers from command-line arguments and prints their sum.

*/

class Addition{
      public static void main(String... args){
             int a=Integer.parseInt(args[0]);
             int b=Integer.parseInt(args[1]);
             int addition=a+b;
             System.out.printf("Sum is %d ad %d is %d ",a,b,addition);
      }
}