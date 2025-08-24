package oops;

public class polymorphisam_overloading {

	public static void main(String[] args) {
		polymorphisam_overloading obj1 = new polymorphisam_overloading();
		obj1.personldetails("kamalesh", 20);
		obj1.personldetails(1234567890, "tiruttani");
		obj1.personldetails(10, 20, 30, "Kamal");

	}
	public void personldetails(int a,int b, int c, String d ) {
		
		System.out.println(a+b+c+d);
	}

	public void personldetails(String name,int age) {
		System.out.println(name+" "+age);
	}
	
	public void personldetails(long ph,String address) {
		System.out.println(ph+" "+address);
	}
}
