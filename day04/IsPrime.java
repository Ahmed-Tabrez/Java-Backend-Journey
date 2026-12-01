import java.util.Scanner;
class IsPrime {
  public static void main(String [] args) 
  {
    Scanner sc = new Scanner(System.in);
	System.out.print("Enter a number : ");
	int num = sc.nextInt();
	
	if(num <= 1)
	{
		System.out.println("Your number is nither prime nor composite");
		return;
	}
	int count = 0;
	
	for(int i = 1 ; i < num / 2; i++)
	{
		if( num % i == 0 ){
			count = count + 1;
		}
	}
	
	if(count > 1)
	{
		 System.out.println("Your number is not  prime : "+num);
	}
	else {
		System.out.println("Your number is  prime : "+num);
	}
	
  }
}  