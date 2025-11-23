/**
2. Greet a user
Take a name as a command-line argument and print:
Hello, <name>!

*/

class printName{
      public static void main(String[] args){
             String firstName	=args[0];
             String secondName	=args[1];
             String lastName	=args[2];
             System.out.printf("Hello -----> %s %s %s",firstName,secondName,lastName);

            
      }
}   