class StudentService 
{
  void swapMarks(Student s1 , Student s2)
   {
	   System.out.println("Before Swapping ....");
     System.out.println("Rahul : "+s1.marks+ "\nAmit : "+ s2.marks );
	 
	int a = s1.marks;
	int b = s2.marks;
	 System.out.println("\nAfter Swapping ....");
	System.out.println("Rahul : "+b+ "\nAmit : "+ a );
	 
   }
}	
	