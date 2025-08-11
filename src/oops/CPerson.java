package oops;

public class CPerson {

	public String Name;
	public int Age;
	protected String CountryName; // protected can be accessible to both parent and child class
	
	public CPerson()
	{
		System.out.println("Default of person");
	}
}
