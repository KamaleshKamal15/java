package oops;

public class abs_child extends abst{

	
	public void mark() {
		System.out.println("67");
		
	}

	
	public void rank() {
		System.out.println("10");
		
	}


	public static void main(String[] args) {
		abs_child c1= new abs_child();
		c1.mark();
		c1.rank();
		c1.result();
	}
}
