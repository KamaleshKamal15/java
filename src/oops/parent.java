package oops;

public class parent extends child{

	public static void main(String[] args) {
		parent b1 = new parent();
		b1.bike(1);
		
		
	}
	public void bike(int a) {
		System.out.println("passion");
	}
}

      class child  {
	public void bike(int a) {
		System.out.println("pulser");
	}
	}
