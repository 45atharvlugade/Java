class collage{
      public static void main(String... args){
             student s1 = new student();
             s1.sno=12343;
             s1.sname="Atharv Lugade";
             s1.fees=134556.00;
             s1.collage="MIT ART DESIGN AND TECHONLOGY";
             s1.course="BTECH in CSE";
          
             System.out.printf("Student id	: %d\n"+
                               "Student Name	: %s\n"+
                               "Student collage : %s\n"+
                               "Student course	: %s\n"+
                               "Student fee	: %.4f\n"+
                               " ",s1.sno,s1.sname,s1.collage,s1.course,s1.fees);
            System.out.println("______________________________________________");

            student s2 = new student();
            s2.sno=12347;
            s2.sname="Prathemsh Kumbhar";
            s2.collage="ITI HAMIDWADA";
            s2.course="ITI";
            s2.fees=23450.03;
            System.out.printf("Student id	: %d\n"+
                               "Student Name	: %s\n"+
                               "Student collage : %s\n"+
                               "Student course	: %s\n"+
                               "Student Fees 	: %.2f"+
                               " ",s2.sno,s2.sname,s2.collage,s2.course,s2.fees);

      }
}