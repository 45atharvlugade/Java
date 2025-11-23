class floatingPoint{
      public static void main(String... args){
/*             
              float f1=1568.68;
D:\Full Stack Java\Core Java Programming\Practice\Day 1>javac floatingPoint.java
floatingPoint.java:3: error: incompatible types: possible lossy conversion from double to float
              float f1=1568.68;
                       ^
1 error

*/

              float f1=1568.68F;  // No Error 
                                  // For Floating point we need to suffix with Capital F

              // conversion from byte short int long to float is possible but no Vice versa

              float f=1999999999;





      }
}