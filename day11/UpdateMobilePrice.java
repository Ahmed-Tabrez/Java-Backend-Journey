class UpdateMobilePrice
{
  public static void main(String [] args)
   {
     Mobile m = new Mobile("Nokia " , 1500);
	 MobileService m1 = new MobileService();
	 System.out.println("Update mobile price : "+m1.updateMobile(m));
	}
}	