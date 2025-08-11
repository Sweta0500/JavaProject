package test;

import java.util.Scanner;

public class PrimeNumberEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		int a;
		Scanner n= new Scanner(System.in); 
		System.out.println("Enter the Number : ");
		a=n.nextInt();
		boolean flag=true;
		if(a==0 || a==1)
		{
			flag=true;
		}
		else if(a==2)
		{
			flag=false;
		}
		else {
		for(int i=2;i<=a/2;i++)
		{
			int res=a%2;
			if(res==0)
			{
				flag=false;
				break;
			}
		}
		}
		if(flag==true)
		{
			System.out.println("The number is Prime number");
		}
		else
		{
			System.out.println("The number is not a Prime number");
		}
	}

}
