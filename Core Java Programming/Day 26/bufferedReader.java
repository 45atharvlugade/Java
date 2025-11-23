/**
This class is used to understand why should we use the BufferedReader Instead using the commandLineArguments 
So BufferedReader provides us 3 Connection
1) out (to print the outputs)
2) err (to print runtime errors)
3) in (to read)

so how should we use this 
*/
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;


class bufferedReader{
      public static void main(String... args) throws IOException {
             BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
             System.out.print("Enter Something ");
             String line = br.readLine();
             System.out.print(line);
      }
}