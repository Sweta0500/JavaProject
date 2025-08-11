package test;

public class ForLoopEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		for (int i = 1; i <= 10; i++) {
			System.out.println(i);
		}
		System.out.println("**********");

		for (int i = 10; i >= 1; i -= 2) {
			System.out.println(i);
		}
		System.out.println("*************");

		int n = 2;
		for (int i = 1; i <= 10; i++) {
			System.out.println(i + "*" + n + "=" + i * n);
		}

		int[] arr1 = { 1, 2, 3, 4, 5 };
		for (int i = 0; i < arr1.length; i++) {
			System.out.println("the elements is " + arr1[i]);
		}
		// For each loop

		for (int val : arr1) {
			if (val == 3) {
				System.out.println("the value is " + val);

			}
		}
		String str="sweta";
		
		for(int i=0;i<str.length();i++)
		{
			System.out.println("the char is "+ str.charAt(i));
		}
	}

}
