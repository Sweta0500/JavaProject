package test;

public class LoopingEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// while loop - 1 to 10

		int i = 1;
		/*
		 * System.out.println(i++); System.out.println(++i);
		 */

		while (i <= 10) {
			System.out.println(i);
			i += 1;
		}
		System.out.println("the end of while loop");

		// 10 - 1
		int n = 10;
		while (n >= 1) {
			if(n==5)
			{
				//System.out.println("Skip");
				n--;
				continue;
			}
			if(n==3)
			{
				break;
			}
			System.out.println(n);
			n--;
		}
		System.out.println("the end");
	}

}
