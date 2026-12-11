class Car 
{
 String brandName;
  
   Car(String brandName)
    {
	 System.out.print("Brand Name : ");
	 // it will not printed
	// System.out.println("Brand Name : "+this.brandName = brandName);
	 System.out.println(this.brandName = brandName);
	 //this.brandName = brandName;
	}
}	