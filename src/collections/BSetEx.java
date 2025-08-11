package collections;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.TreeSet;

public class BSetEx {
	
	public static void main(String[] args) {

	HashSet<String> set1= new HashSet<String>();
	
	set1.add("smith");
	set1.add("david");
	set1.add("ani");
	set1.add("david");
	//set1.add(null);
	
	System.out.println("The set 1 is "+ set1);
	
	//Tree Set will sort, no duplicates
	TreeSet<String> set2=  new TreeSet<String>();
	
	set2.add("gen");
	set2.add("zen");
	set2.add("den");
	set2.add("gen");
	
	System.out.println("The set 2 is "+ set2);
	
	//set can be in array list but set can't do sort 
	ArrayList<String> list1= new ArrayList<String>(set2);
	System.out.println(list1);
	
	}	
}
