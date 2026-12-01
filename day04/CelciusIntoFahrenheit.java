class CelciusIntoFahrenheit 
{
  public static void main(String [] args) 
  {
    CelciusIntoFahrenheit.CelciusToFahrenheit(78);
  }
  
  public static void CelciusToFahrenheit(double celcius)
  {
    double fahrenheit = (celcius *  1.8) + 32;
	System.out.println("Fahrenheit : " + fahrenheit);
  }
}  
class FahrenHeitCalculator {
 
  public static void main(String [] args) 
  {
  //  FahrenHeitCalculator.CelciusToFahrenheit(78);
	//System.out.println("Fahrenheit : " + fahrenheit);
//	int result = FahrenHeitCalculator(78).fahrenheit; already return the value , why we are calling fahrenheit because we can pass the value in this method 
//	System.out.println(" Fahrehheit " +fahrenheit);
     double result = CelciusToFahrenheit(78);
	System.out.println("FahrenHeit : " +result);
  }
  
  public static double CelciusToFahrenheit(double celcius)
  {
    double fahrenheit = (celcius *  1.8) + 32;
	return fahrenheit;
	
  }
}
