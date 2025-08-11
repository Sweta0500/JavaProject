package collections;

import java.util.HashMap;

public class CMapEx {

	public static void main(String[] args)
	{
	
		HashMap<String,Integer> basket = new HashMap<String, Integer>();
		
		basket.put("item1", 11);
		basket.put("item2", 22);
		basket.put("item3", 33);
		basket.put("item4", 44);
		
		System.out.println("The items in the basket is "+ basket);
		
		basket.put("item4", 45);
		System.out.println("The changed items in the basket is "+ basket);
		
		basket.remove("item2");
		System.out.println("The deteled items in the basket is "+ basket);
		
		/*basket.put("item5", null);// null in key
		basket.put(null,66);// null in value
		System.out.println("The changed items in the basket is "+ basket);*/
		
		for(String item : basket.keySet())
		{
			System.out.println("The item is "+item);
			System.out.println("The item quantity is "+ basket.get(item));
		}
		
		for (Integer val : basket.values())
		{
			System.out.println("the value is "+val);
		}
		
		String str="clean for green for red";
		
		String[] arr1= str.split(" ");
		HashMap<String,Integer> map1 = new HashMap<String, Integer>();
		
		for(String word : arr1)
		{
			if(!map1.keySet().contains(word))
			{
				map1.put(word, 1);
			}
			else
			{
				map1.put(word, map1.get(word)+1);
			}
		}
		System.out.println("The result is "+map1);
		
	}
}
