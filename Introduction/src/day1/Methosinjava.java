package day1;

public class Methosinjava {

	public static void main(String[] args) {
		Methosinjava d = new Methosinjava();
		String name= d.getData();
		System.out.println(name);
		//access another class using access method and object
		MethodUserData d1 = new MethodUserData();
		String name1= d1.getuserData();
		System.out.println(name1);
		getData1();// without object we can declare and get output if we mention static
		

	}
	public String getData() 
	{
		System.out.println("Hello world");//If we want to access class we need to create methods for that class
		return "Bandakshari";
	}
	
	public static String getData1() // if I put static method is belong class not for object
	{
		System.out.println("Hello world");
		return "Bandakshari";
	}

}
