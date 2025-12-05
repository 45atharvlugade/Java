import java.util.Scanner;
class vowel1{
      public static void main(String... args){
             Scanner scan = new Scanner(System.in);
    
             System.out.print("Enter the Character ---- > ");

             char ch = scan.next().toLowerCase().charAt(0);

             if(ch=='a' || ch =='e' || ch =='i' || ch=='o' ||ch=='u')
                 System.out.print("Vowel");
             else 
                 System.out.println("Consonant");
       }
}