public class main2{
       public static void main(String... args){
              Student s1 = new Student();
              Student s2 = new Student();
              Student s3 = new Student();
 
              s1.studentID	=1122;
              s1.studentName	="Atharv Lugade";
	      s1.studentCollage	="MIT ART DESIGN AND TECHNOLOGY";
              s1.studentCourse="Btech";
             
              s2.studentID	=1123;
              s2.studentName	="Babu Lugade";
	      s2.studentCollage	="MIT ART DESIGN AND TECHNOLOGY";
              s2.studentCourse="Btech";
             
              s3.studentID	=1121;
              s3.studentName	="ParagLugade";
	      s3.studentCollage	="MIT ART DESIGN AND TECHNOLOGY";
              s3.studentCourse="Bsc";
             

             Student[] students = {s1,s2,s3};

       }
}