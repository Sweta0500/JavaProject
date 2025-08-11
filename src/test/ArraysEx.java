package test;

public class ArraysEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr1= {21,23,43,34,45};
		
		System.out.println("Total in array : " + arr1.length);
		System.out.println("First index in array : " + arr1[0]);
		System.out.println("Last index in array : " + arr1[arr1.length-1]);
		
		String[] str1 = {"ab","bc","cd","de"};
		
		System.out.println("String index in array : "+ str1[2]);
		
		String str2= "she is my best friend";
		String[] str3=str2.split(" ");//{"she","is","my"}
		
		System.out.println(" total num in this string is "+ str3);//Looping 
		System.out.println(" total num in this string is "+ str3.length);
	}

}
