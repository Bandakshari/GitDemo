package day1;

public class ChildInheritance extends Parentinheritance {

	public static void main(String[] args) {
		
		ChildInheritance c= new ChildInheritance();
		c.colour();
		c.breaks();
		c.gear();
		c.engine();
		

	}
	public void engine()
	{
		System.out.println("New engine implemeneted");
	}
	public void colour()
	{
		System.out.println(colour);
	}

}
