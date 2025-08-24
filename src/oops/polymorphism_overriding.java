package oops;

public class polymorphism_overriding {
	
	public static void main(String[] args) {

		animal ani = new animal();
		ani.makesound();
		
		animal mydog = new dog();
		mydog.makesound();
		animal mycat = new cat();
		mycat.makesound();
		}
	}
class animal{
	public void makesound() {
		System.out.println("Some generic animal sound");
	}
}

class dog extends animal{
	public void makesound() {
		System.out.println("Woof!");
	}
}

class cat extends animal{
	public void makesound() {
		System.out.println("Meow!");
	}
}