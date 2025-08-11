package oops;

public class EInsurance extends DCitizen {
	
	public int InsuranceId;

	public EInsurance()
	{
		super();
		System.out.println("Default of insurance");
	}
	
	public void print()
	{
		super.print();
		System.out.println("Insurance ID is "+InsuranceId);
	}
	public void print(String message)// overriding polymorphism
	{
		System.out.println("Typing some message "+message);
	}
}
