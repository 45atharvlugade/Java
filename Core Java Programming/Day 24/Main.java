public class Main{
       public static void main(String... args){
              student s1 = new student();
              s1.sno=123;
              s1.sname="Atharv Lugade";
              s1.fees=12000.00;
              s1.collage="MIT ADT University";
              s1.course="B Tech in Computer Science Engg";

              System.out.printf("Student Number : %d\nStudent Name : %s\nStudent Collage : %s\nStudent Course:%s\nStudent Fees : %f",s1.sno,s1.sname,s1.collage,s1.course,s1.fees);
       }
}