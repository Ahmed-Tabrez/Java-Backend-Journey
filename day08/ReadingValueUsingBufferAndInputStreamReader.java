import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

class ReadingValueUsingBufferAndInputStreamReader {
  public static void main(String [] args) throws IOException
   {
	   BufferedReader reader  = new BufferedReader(new InputStreamReader(System.in));
	    
		System.out.print("Enter the char : ");
	    String character = reader.readLine();
		System.out.println(character.charAt(0));
   }
}   
     