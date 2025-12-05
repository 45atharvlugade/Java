/* 

Trying to learn the behaviour of the Arithmatic Operators in Java 

*/

class Main1{
      public static void main(String... args){
              
             int a = 10;
             int b = 20;
/*
           //  System.out.println(a+b);
 
//D:\Full Stack Java\Core Java Programming\Day 32>java Main1.java
//30

*/ 
            
             // Trying to add the Two Boolean Values
         //    System.out.print(true+true);
         //    System.out.println(true+false);
/*
D:\Full Stack Java\Core Java Programming\Day 32>java Main1.java
Main1.java:21: error: bad operand types for binary operator '+'
             System.out.print(true+true);
                                  ^
  first type:  boolean
  second type: boolean
Main1.java:22: error: bad operand types for binary operator '+'
             System.out.println(true+false);
                                    ^
  first type:  boolean
  second type: boolean
2 errors
error: compilation failed
*/

              // lets try the Addition iof the Two Byte Digits 

/*              
              byte b1 = 11;
              byte b2 = 20;

              System.out.println(b1+b2);


D:\Full Stack Java\Core Java Programming\Day 32>java Main1.java
31


*/
/*        // Trying to Understand the Errors While performing the Arthmatic Operatuions with ther Bytes 
         
              byte b1 = 11;
              byte b2 = 20;
              byte b3 = b1+b2;
              System.out.println(b3);

D:\Full Stack Java\Core Java Programming\Day 32>java Main1.java
Main1.java:57: error: incompatible types: possible lossy conversion from int to byte
              byte b3 = b1+b2;
                          ^
1 error
error: compilation failed

*/ 

// So the Default Type is int so we need to Type cast them 

// Now Lets Understabnd the behaviour of the int and the STring 
/*   
       System.out.println("a+b"+a+b); // defaulty converted to STring Type becuse the Aritmatic operations start  Executing left Side from the Left 
//D:\Full Stack Java\Core Java Programming\Day 32>java Main1.java
//a+b1020
*/


// Lets Bring the Twist in our Code 

//         System.out.println("a+b"+(a+b));

/*     // Brackets get the M0ore4 priority 
D:\Full Stack Java\Core Java Programming\Day 32>java Main1.java
a+b30
*/

// now lets Bring the Cahr in the Vision 
 
 char c = 'a';
 System.out.println(c+a+b);
// a asci character is converted to int ttype which is 96 then addition is don 
//  i.e 97+10+20
//  127
// D:\Full Stack Java\Core Java Programming\Day 32>java Main1.java
// 127
  

// Lerts Bring Some Maths in  t his 


int result = a+b+'c'*10*(12+13)/2;

// we will solve first ans will be matched 

// barcket will be solved first 
// a+b+'c'*10*(25)/2
// A+b+97*10*25/2
// 30+12375
// 12405
System.out.println(result);

/*
D:\Full Stack Java\Core Java Programming\Day 32>java Main1.java
12405
*/


      }
}
