package collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class ArrayListEx {

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String[] name = {"sweta","anu","reshu"};
		System.out.println("the second name is "+name[2]);
		System.out.println("                       ");
		System.out.println("***********************");
		System.out.println("                       ");
		
		ArrayList<String> list1= new ArrayList<String>();
		
		list1.add("sweta");
		list1.add("anu");
		list1.add("radha");
		list1.add("reshu");
		list1.add("sweta");
		list1.add("  ");
		//list1.add(null); //it will not allow null in ArrayList
		
		System.out.println("The list in Array list is "+list1);
		System.out.println("The size of the list is "+ list1.size());
		System.out.println("The first name in the list is "+ list1.get(0));
		System.out.println("The last name in the list is "+ list1.get(list1.size()-1));
		System.out.println("                       ");
		System.out.println("***********************");
		System.out.println("                       ");
		
		list1.add(1, "anuradha"); //.add will add the value in the list 
		System.out.println("The list after updated name is "+ list1);
		System.out.println("                       ");
		System.out.println("***********************");
		System.out.println("                       ");
		
		list1.set(3, "sneha"); // .set will change the value in the list
		System.out.println("The list after updated name is "+ list1);
		System.out.println("                       ");
		System.out.println("***********************");
		System.out.println("                       ");
		
		list1.remove(2);
		System.out.println("Remove the third name in the list and updated list is "+ list1);
		System.out.println("                       ");
		System.out.println("***********************");
		System.out.println("                       ");
		
		// Iterate through the list - for, for each and iterator
		for(int i=0; i<list1.size();i++) {
			System.out.println("Element name "+list1.get(i));
		}
		System.out.println("                       ");
		System.out.println("***********************");
		System.out.println("                       ");
		
		for( String Value : list1)
		{
			System.out.println("Element value "+ Value);
		}
		System.out.println("                       ");
		System.out.println("***********************");
		System.out.println("                       ");
		
		//sort - ascend
		Collections.sort(list1);
		
		// Iterator
		Iterator<String> itr = list1.iterator();
		
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}
		System.out.println("                       ");
		System.out.println("***********************");
		System.out.println("                       ");
		
		//sort - descend
		//Collections.reverse(list1);
		Collections.sort(list1, Collections.reverseOrder());
		System.out.println(list1);
	}

}
