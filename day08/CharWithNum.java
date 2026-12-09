class CharWithNum {
  public static void main(String [] args)
   {
     /*char ch = 'A';
	 System.out.println(ch+1);  // (65+1)
	 
	 char ch1 = 'A';  // 65
     System.out.println((int) ch1); 
	 
	 char ch2 = 65;  
     System.out.println(ch);  // A
	
	 char ch3 = 'a';  // 97
     ch3++;  // b
     System.out.println(ch3); 
	 */
	 char ch1 = 'A'; // 65
     char ch2 = 'B'; //66

     System.out.println(ch1 + ch2); // 131
	 
	 char ch3 = 'A';
     System.out.println(ch3 + "B");  // AB // if you are adding with String with char
	 
	 char ch4 = '\u0041';
     System.out.println("Ch4 "+ch4); 
   }
}