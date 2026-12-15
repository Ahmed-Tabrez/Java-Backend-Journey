class Driver 
{
  public static void main(String [] args)
   {
     Student s1 = new Student("Tabrez " ,89);
	 Student s2 = new Student("Ahmed " ,70);
	 StudentService ss1 = new StudentService();
	 ss1.swapMarks(s1 , s2);
   }
}	