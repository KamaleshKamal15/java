package oops;

public class interface_child implements interface_parent{

	public static void main(String[] args) {
		interface_child obj1= new interface_child();
		obj1.name();
		obj1.phonenum();
		obj1.age();
		obj1.address();
		obj1.aadharnum();
	}

	@Override
	public void name() {
		System.out.println("Kamalesh");
	}

	@Override
	public void phonenum() {
		System.out.println("123456789");
	}

	@Override
	public void age() {
		System.out.println("20");
		
	}

	@Override
	public void address() {
		System.out.println("Tiruttani");
	}

	@Override
	public void aadharnum() {
		System.out.println("9876543210");
		
	}

}
