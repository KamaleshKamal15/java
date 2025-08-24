package oops;

public class child_inheritance extends Grands_inheritance{
	
	public static void main(String[] args) {
		child_inheritance ci= new child_inheritance();
		ci.vehicle();
		ci.Gold();
		ci.Money();
		
	}
 
	public void vehicle() {
		System.out.println("Two wheeler");
	}
}
