class IncrementDecrementOP{
      public static void main(String... args){ 
      int a=10;
/*
      System.out.println(a++);   // First Read then increase but written the readed value 

D:\Full Stack Java\Core Java Programming\Day 33>java IncrementDecrementOP.java
10
*/
/*
       System.out.println(++a);  // First Increase then Return the Increased value

 D:\Full Stack Java\Core Java Programming\Day 33>java IncrementDecrementOP.java
11
 
*/
      
       System.out.println(++a);
       System.out.println(a);
        System.out.println("----------------------------");
       a =10;
       System.out.println(a++);
       System.out.println(a);
        


      } 
}