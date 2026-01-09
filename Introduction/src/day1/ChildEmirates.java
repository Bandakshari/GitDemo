package day1;

public class ChildEmirates extends ParentAirCraft {

	public static void main(String[] args) {
	
		ChildEmirates c = new ChildEmirates(); // inheriheted the child class
		c.bodyColor();
		c.engine();
		c.safetyGuideline();
		
		//ParentAirCraft p = new ParentAirCraft();// Cannot instantiate the type ParentAirCraft

	}

	@Override
	public void bodyColor() {
		
		System.out.println("bodycolour");
		
	}

}
