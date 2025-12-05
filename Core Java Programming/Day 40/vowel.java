import java.util.Scanner;
class vowel{
      public static void main(String... args){
             Scanner scan = new Scanner(System.in);
System.out.println("Enter the Character");
             char ch = scan.next().charAt(0);
             
             switch(ch){

                 case 'a':
                          System.out.printf("%d a Vowel",ch);  
                 case 'u':
                          System.out.printf("%d a Vowel",ch);  
                 case 'o':
                          System.out.printf("%d a Vowel",ch);  
                 case 'i':
                          System.out.printf("%d a Vowel",ch);  
                 case 'e':
                          System.out.printf("%d a Vowel",ch);  
                 default :
                          System.out.printf("%d a Consonant",ch);  
    
              }
      }
}