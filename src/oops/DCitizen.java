package oops;

public class DCitizen extends CPerson {
	// CPerson- parent class, DCitizen- child class
	public int SSN;
	
	public DCitizen()
	{
		super();
		System.out.println("Default of citizen");
	}
	
	public DCitizen(String Name, String CountryName, int Age, int SSN)
	{
		super();
		System.out.println("Parameterized of citizen");
		this.Age= Age;
		this.CountryName= CountryName;
		this.Name= Name;
		this.SSN= SSN;
	}
	public void DisplayDetails()
	{
		System.out.println("***"+ Name+" "+CountryName+" "+ Age+" "+SSN+"***");
	}
	public void print()
	{
		System.out.println("SSN is "+SSN);
	}
}
