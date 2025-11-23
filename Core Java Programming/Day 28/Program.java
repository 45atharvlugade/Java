/** 
devlop a program to read rthe Student values from the Keyboard dynamically 
  sno,sname,fee,email,mobile,gender,studyingComplited(boolean)
  Read Above Values and store them into Student Instance 

  Read And display Above Values from Student instance..... 
*/

import java.util.Scanner;

class Student{
      int 	sid;
      String 	sname;
      double	fee;
      String	email;
      long 	mobile;
      String	gender;
      boolean	studyingComplited;
}
class Program{
      public static void main(String... args){
Scanner scan = new Scanner(System.in);
             Student s = new Student();
             System.out.print("Enter Student id");
             s.sid=scan.nextInt();
                 scan.nextLine();
             System.out.print("Enter Student Name ");
             s.sname=scan.nextLine();
             System.out.print("Enter Student Fee");
             s.fee=scan.nextDouble();
             System.out.println("Enter Student Email");
             s.email=scan.next();
             System.out.println("Enter Student Mobile ");
             s.mobile=scan.nextLong();
             System.out.println("Enter Student Gender");
             s.gender=scan.next();
             System.out.println("Enter Student Studying Complited ");
             s.studyingComplited=scan.nextBoolean();


            System.out.println("Enter Student id\t"+s.sid);
            System.out.println("Enter Student Name\t"+s.sname);
            System.out.println("Enter Student fee\t"+s.fee);
            System.out.println("Enter Student Email\t"+s.email);
            System.out.println("Enter Student mobile\t"+s.mobile);
            System.out.println("Enter Student Gender\t"+s.gender);
            System.out.println("Enter Student Studying Complited ? "+s.studyingComplited);
       
      }
}