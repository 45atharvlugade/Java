class main2_integer{
      public static void main(String... args){
/*     
           int i=10000000000000000000;
                  D:\Full Stack Java\Core Java Programming\Practice\Day 1>javac main2                        _integer.java
                  main2_integer.java:3: error: integer number too large
                  int i=10000000000000000000;
            ^
1 error
*/
/*
            int i=1000000000000000000L;
            D:\Full Stack Java\Core Java Programming\Practice\Day 1>javac main2_integer.java
            main2_integer.java:11: error: incompatible types: possible lossy conversion from              long to int
            int i=1000000000000000000L;
                  ^
1 error
*/
           int i=1000;
           System.out.printf("value of i is %d",i);
  /*
           System.out.print(1000000000000000);
           
           D:\Full Stack Java\Core Java Programming\Practice\Day 1>java main2_integer.java
           main2_integer.java:22: error: integer number too large
           System.out.print(1000000000000000);
                            ^
1 error
          error: compilation failed
*/

          System.out.print(1000000000000000L);
    }
}