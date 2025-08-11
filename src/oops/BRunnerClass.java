package oops;

public class BRunnerClass {

	public static void main(String[] args)
	{
		/*AEmployee emp= new AEmployee();
		emp.Name= "Sweta";
		emp.EmpId= 100;
		emp.DisplayName();
		
		AEmployee emp1= new AEmployee();
		emp1.Name= "Varun";
		emp1.EmpId= 101;
		emp1.DisplayName();
		//Parameterized 
		AEmployee emp2= new AEmployee("Nivi",102);
		emp2.DisplayName();
		//Static
		AEmployee.DisplaySalary();*/
		
		//Inheritance
		System.out.println("*** ct1 ***");
		DCitizen ct1= new DCitizen();
		ct1.Name= "anu";
		ct1.Age= 40;
		ct1.SSN= 111;
		ct1.CountryName="India";
		ct1.print();
		
		System.out.println("*** ct2 ***");
		DCitizen ct2= new DCitizen("Reshu","India",30,123);
		ct2.DisplayDetails();
		ct2.print();
		// In para cons, you need a function like "DisplayDetails" to give the output in parameters in method
		
		System.out.println("*** ins ***");
		EInsurance ins= new EInsurance();
		ins.InsuranceId= 1000;
		ins.SSN= 234;
		ins.print();
		ins.print("'to call you'");// overriding polymorphism
		
		IciciBank ici= new IciciBank();
		ici.getBalance();
		
		LEncapsulation en= new LEncapsulation();
		en.setSalary(5000);
		System.out.println("The salary is "+en.getSalary());
	}
	
}
