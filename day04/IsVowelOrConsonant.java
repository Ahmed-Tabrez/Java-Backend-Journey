import java.util.Scanner;
class IsVowelOrConsonant {
  public static void main(String [] args)
   {
     Scanner sc = new Scanner(System.in);
	 System.out.print("Enter a character : ");
	 char ch = sc.next().charAt(0);
	 
// 	 if(Character.isVowel(ch)) is vowel is not avaialable in Character class 
	 if( (ch == 'a') || (ch == 'u') || (ch == 'e') || (ch == 'i') ||(ch ==  'o'))
	 {
	   System.out.println("Your character is vowel: "+ch);
	 }
	 
	 else if((ch == 'A') || (ch == 'B') || (ch == 'E') || (ch == 'I') ||(ch ==  'O'))
	 {
	   System.out.println("Your character is Vowel is : "+ch);
	 }
	 else 
	  {
	    System.out.print("Your character is Consonant : "+ch);
	  }
	  
   }
}  
/*
class IsVowelOrConsonantUsingloop
{
	
	for(int ch = 65 ; int <= 125 ; ch++ )
	 {
		 if(
	   System.out.println("Your character is vowel: "+ch);
	 }
	 
	 else if((ch == 'A') || (ch == 'B') || (ch == 'E') || (ch == 'I') ||(ch ==  'O'))
	 {
	   System.out.println("Your character is Vowel is : "+ch);
	 }
	 else 
	  {
	    System.out.print("Your character is Consonant is : "+ch);
	  }
	  
	  */
	
	  
	  