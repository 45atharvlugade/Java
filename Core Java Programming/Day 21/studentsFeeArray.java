/**
    Date 	: 14/11/2025
    Description : This Class is Used to store the fee of the 5 students fee to remove the static ness of the program

 
  Note : we cannot print like this 
             printf("The Referenced Address of variable of the StudentsFee array object is %s",studentsfee);
             printf("studentsfee[0] is %d , studentsfee[1] is %d , studentsfee[2] is %d , studentsfee[3] is %d , studentsfee[4] is %d",studentsfee[0],studentsfee[1],studentsfee[2],studentsfee[3],studentsfee[4]);

   
                  
*/

class studentsFeeArray{
      public static void main(String... args){
             double[] studentsfee={12300.00,324500.88,54586.09,67879.00,99890.00};

// ----------------------------------------------------------------------------------------------------------------------------------------------------

/*

 
  Note : we cannot print like this 
             printf("The Referenced Address of variable of the StudentsFee array object is %s",studentsfee);
             printf("studentsfee[0] is %d , studentsfee[1] is %d , studentsfee[2] is %d , studentsfee[3] is %d , studentsfee[4] is %d",studentsfee[0],studentsfee[1],studentsfee[2],studentsfee[3],studentsfee[4]);
        

           D:\Full Stack Java\Core Java Programming\Day 21>java studentsFeeArray.java
The Referenced Address of variable of the StudentsFee array object is [D@140e5a13studentsfee[0] is Exception in thread "main" java.util.IllegalFormatConversionException: d != java.lang.Double
        at java.base/java.util.Formatter$FormatSpecifier.failConversion(Formatter.java:4662)
        at java.base/java.util.Formatter$FormatSpecifier.printInteger(Formatter.java:3200)
        at java.base/java.util.Formatter$FormatSpecifier.print(Formatter.java:3155)
        at java.base/java.util.Formatter.format(Formatter.java:2761)
        at java.base/java.io.PrintStream.format(PrintStream.java:1183)
        at java.base/java.io.PrintStream.printf(PrintStream.java:1081)
        at studentsFeeArray.main(studentsFeeArray.java:11)


*/


             System.out.println(studentsfee[0]);
             System.out.println(studentsfee[1]);
             System.out.println(studentsfee[2]);
             System.out.println(studentsfee[3]);
             System.out.println(studentsfee[4]);



      }
}
