package day1;

public class Overloading extends Parentinheritance{
	
	public void breaks()
	{
		System.out.println("Breaks in child class is implemented");
	}
	
	public void getData(int a)
	{
		System.out.println(a);
	}
	
	public void getData(String a)
	{
		System.out.println(a);
	}
	public void getData(int a , int b)
	{
		System.out.println(b);
	}

	public static void main(String[] args) {
		Overloading c= new Overloading();
		c.getData(2);
		c.getData("hello");
		c.getData(2,5);
		c.breaks();
		
	}	

}
