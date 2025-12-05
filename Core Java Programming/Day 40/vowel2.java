import java.util.Scanner;
class vowel2{
      public static void main(String... args){
             Scanner scan = new Scanner(System.in);

             char ch =scan.next().toLowerCase().charAt(0);

             switch(ch) {

                      case 'u':
                      case 'o':
                      case 'i':
                      case 'e':
                      case 'a':
                                System.out.print("Vowel");
                                break;
                      default : 
                                System.out.println("Consonant");
             }
       }
} 