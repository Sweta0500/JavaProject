package test;

public class NumbersEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int num1= 10;
		int num2= 20;
		
		int result= addiction(num1, num2);
		int result1= subtraction(num1, num2);
		
		System.out.println("The result is " + result);
		System.out.println("The result is " + result1);
	}
	
	public static int addiction(int a, int b)
	{
		return a+b;
	}

	public static int subtraction(int a, int b)
	{
		return a-b;
	}
}
