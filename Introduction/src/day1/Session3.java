package day1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Session3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int myNum = 5;
		String website = "Rahul Shetty Academy";
		char letter = 'r';
		double dec = 5.99;
		boolean myCard = true;

		System.out.println(myNum+"is the value stored in the myNum variable");
		System.out.println(website);
		//Arrays -
		int[] arr = new int[5];// 5, 10
		arr[0] = 1;
		arr[1] = 2;
		arr[2]= 4;
		arr[3]= 5;
		arr[4]= 6;


		int[] arr2 = {1,2,4,5,6};

		System.out.println(arr2[0]);







		//for loop arr.length - 5
		for(int i = 0; i< arr.length; i++) //4
		{

		System.out.println(arr[i]);
		}

		for (int i =0;i<arr2.length; i++)
		{
		System.out.println(arr2[i]);
		}

		String[] name = {"rahul", "shetty", "selenium"};

		for(int i =0; i<name.length;i++)
		{
		System.out.println(name[i]);
		}

		for( String s: name)
		{
		System.out.println(s);
		}
      
		ArrayList<String> a= new ArrayList<String>();
		a.add("Bandhu");//add
		a.add("gowda");
		a.add("selenium");
		//a.remove(2);//remove
		System.out.println(a.get(1));
		
		for(int i=0;i<a.size();i++)
		{
			System.out.println(a.get(i));
		}
		
		//enhanced for loop
		for(String val:a)
		{
			System.out.println(val);
		}
		
		//item is present in arraylist
		System.out.println(a.contains("selenium"));
		String[] name1 = {"rahul", "shetty", "selenium"};
		List<String> name1ArrayList = Arrays.asList(name1);
		name1ArrayList.contains("selenium");

	}

}
