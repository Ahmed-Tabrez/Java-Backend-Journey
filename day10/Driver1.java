/*Create two classes: Student and Result.
- In Student, declare name and marks.
- Initialize them using a constructor.
- In Result, create a method updateMarks(Student s).
- Increase the student's marks by 5.
- Print the updated marks from Main.
*/
class Driver1
{
 public static void main(String[] args)
  {
    Student s1 = new Student("Tabrez", 89);
	Result r1 = new Result();
	r1.updateMarks(s1);
	System.out.println("Name \t: " +s1.name);
	System.out.println("Updated : "+s1.marks);
  }
}   
	