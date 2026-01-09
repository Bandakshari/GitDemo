package Streams;

import java.util.ArrayList;

public class Test1 {

	public static void main(String[] args) {
		 // Count the number of names starting with alphabet B
		
		ArrayList<String> names = new ArrayList<String>();
		names.add("Bandhu");
		names.add("Meena");
		names.add("Umesh");
		names.add("Bandamma");
		names.add("Balaji");
		int count=0;
		
		for(int i=0;i<names.size();i++)
		{
			String actual = names.get(i);
			if(actual.startsWith("B"))
			{
				count++;
			}
			
		}
		System.out.println(count);
	}

}
