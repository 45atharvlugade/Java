/** 
Date		: 13/11/2025
Descrpiton 	: this class is used for the testing purpose to understand  the various types                         
                  of the Compile Time Errors 
*/

class main4_Char{
      public static void main(String... args){
/* 
      char ch='98';

D:\Full Stack Java\Core Java Programming\Practice\Day 1>javac main4_Char.java
main4_Char.java:3: error: unclosed character literal
      char ch='98';
              ^
main4_Char.java:3: error: unclosed character literal
      char ch='98';
                 ^
2 errors

*/
       char ch=98;
      System.out.print(ch); // ---> b
/*
      char ch="ctrdrtd5y";
D:\Full Stack Java\Core Java Programming\Practice\Day 1>javac main4_Char.java
main4_Char.java:19: error: variable ch is already defined in method main(String...)
      char ch="ctrdrtd5y";
           ^
main4_Char.java:19: error: incompatible types: String cannot be converted to char
      char ch="ctrdrtd5y";
              ^
2 errors
*/
      }
}