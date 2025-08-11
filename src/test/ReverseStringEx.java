package test;

import java.util.Scanner;

public class ReverseStringEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str="Anuradha";
		String r="";
		
		for(int i=str.length()-1;i>=0;i--)
		{
			r=r+str.charAt(i);
		}
		System.out.println("The result of reversal string is "+r);
		System.out.println("************");
		
		String name;
		Scanner data= new Scanner(System.in);
		System.out.println("Enter the name: ");
		name= data.next();
		
		System.out.println(name);
		//String n="madam";
		String m="";
		
		for(int i=name.length()-1;i>=0;i--)
		{
			m+=name.charAt(i);
		}
		
		if(m.equals(name))
		{
			System.out.println("This is Palindrome");
		}
		else
		{
			System.out.println("This is not a Palindrome");
		}
		System.out.println("*************");
		
		String s="My name is Sweta";
		String[] a=s.split(" ");
		String d="";
		
		for(int i=a.length-1;i>=0;i--)
		{
			d+=" "+a[i]+" ";
		}
		System.out.println("Reverse the string :"+"*"+ d.trim()+"*");// trim is used to remove whitespace at frist and last
	}

}
