/*Q15. Two classes accessing each other's methods

Create two classes: Student and College.
- In Student, create a method getStudentName() that returns a student's name.
- In College, create a method displayStudent() that calls the Student class method.
- Create the required objects in Main.
- Display the student's name.*/

class Student
{
  public String studentName;
  
  Student(String studentName)
  {
	  this.studentName  = studentName;
  }
  
   String getStudentName(){
  
   return studentName;
  }
} 