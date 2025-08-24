package oops;

     
class chitu extends murugan{
	void mummy() {
		System.out.println(" murugan husband");
	}
}

	class murugan {
		void daddy() {
			System.out.println("chitra");
		
		}
	}
class kaviya extends murugan{
	void sis(){
		System.out.println("murugan daughter");
	}
}
class kamaleshh extends chitu{
	void son () {
		System.out.println("murugan son");
	}
}
public class chithra {
	
	public static void main(String[] args) {
		kamaleshh mom =new kamaleshh();
		mom.mummy();
		mom.daddy();
		mom.son();
	}
	
	
}
        