package oops;

public class AEmployee {

	public String Name;
	public int EmpId;
	private static int Salary= 20000;
	
	public AEmployee()
	{
		System.out.println("The default constructor");
		System.out.println("**************");
	}
	public AEmployee(String Name, int var2)
	{
		this.Name= Name;
		this.EmpId= var2;
		System.out.println("The parameterized constructor");
		System.out.println("**************");
	}
	public void DisplayName()
	{
		System.out.println("The Name of the Employee is "+ Name);
		System.out.println("The ID of the Employee is "+ EmpId);
		System.out.println("**************");
	}
	public static void DisplaySalary()
	{
		System.out.println("Salary of the Employee is "+ Salary);
	}
}

